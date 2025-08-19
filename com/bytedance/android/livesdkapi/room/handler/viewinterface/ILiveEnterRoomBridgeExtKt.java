package com.bytedance.android.livesdkapi.room.handler.viewinterface;

import android.os.Bundle;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomCallback;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomParams;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomScene;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessBridge;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessSession;
import com.bytedance.android.livesdkapi.room.handler.enterroom.PreviewReportBuilder;
import com.bytedance.android.livesdkapi.room.handler.enterroom.PreviewReportData;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IPreviewBridgeHost;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.livesdk.preview.merge.AbsMergeWidget;
import com.bytedance.livesdk.preview.merge.MergeDataContext;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ILiveEnterRoomBridgeExtKt {
    public static final <T extends AbsMergeWidget & IPreviewBridgeHost> ILivePreviewBusinessBridge createPreviewDefaultBridge(final T t2, final ILiveEnterRoomScene scene) {
        Intrinsics.checkNotNullParameter(t2, "<this>");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (t2.getLoadedEnvironment() != AbsMergeWidget.MergeWidgetEnvironment.PREVIEW) {
            return null;
        }
        return new ILivePreviewBusinessBridge(scene) { // from class: X.0s4y
            public final C1617320s51 LIZ;

            @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessBridge
            public final ILivePreviewBusinessSession getSession() {
                return this.LIZ;
            }

            @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessBridge
            public final Observable<Unit> observeVHSelect() {
                return ((IPreviewBridgeHost) this.LIZIZ).getVhSelectObservable();
            }

            @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessBridge
            public final boolean enterRoom(ILiveEnterRoomCallback callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.LIZIZ.getLoadedEnvironment() != AbsMergeWidget.MergeWidgetEnvironment.PREVIEW) {
                    return false;
                }
                ILiveEnterRoomParams enterParams = callback.getEnterParams(this.LIZ);
                String name = enterParams.getEnterKey().getName();
                String clickMethod = enterParams.getClickMethod();
                Bundle businessBundle = enterParams.getBusinessBundle();
                Bundle firstRoomLogParams = enterParams.getFirstRoomLogParams();
                Map<String, String> commonLogParams = enterParams.getCommonLogParams();
                callback.onBeforeEnterRoom(this.LIZ);
                this.LIZIZ.mergeEnterRoomWithAction(name, businessBundle, clickMethod, firstRoomLogParams, commonLogParams);
                return true;
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [X.0s51] */
            {
                this.LIZ = new ILivePreviewBusinessSession(scene) { // from class: X.0s51
                    public final ILiveEnterRoomScene LIZ;

                    @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessSession
                    public final ILiveEnterRoomScene getScene() {
                        return this.LIZ;
                    }

                    @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessSession
                    public final DataCenter getDataCenter() {
                        return this.LIZIZ.dataCenter;
                    }

                    {
                        this.LIZ = scene;
                    }
                };
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessBridge
            public final void sendLogger(String eventName, Map<String, String> logExtra) {
                Function2<String, HashMap<String, String>, Unit> previewMobAction;
                Map<String, String> map;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(logExtra, "logExtra");
                MergeDataContext mergeContext = this.LIZIZ.getMergeContext();
                if (mergeContext != null && (previewMobAction = mergeContext.getPreviewMobAction()) != 0) {
                    if (logExtra instanceof HashMap) {
                        map = logExtra;
                    } else {
                        map = new HashMap<>(logExtra);
                    }
                    previewMobAction.invoke(eventName, map);
                }
            }

            @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessBridge
            public final void sendLogger(String eventName, Function1<? super PreviewReportBuilder, Unit> builder) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(builder, "builder");
                PreviewReportBuilder previewReportBuilder = new PreviewReportBuilder(this.LIZIZ.dataCenter);
                builder.invoke(previewReportBuilder);
                PreviewReportData previewReportDataBuild = previewReportBuilder.build();
                previewReportDataBuild.setDataCenter(previewReportDataBuild.getDataCenter());
                sendLogger(eventName, previewReportDataBuild.getReportMap());
            }
        };
    }
}
