package com.ss.android.ugc.aweme.servicimpl;

import X.InterfaceC544340LGj;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.external.ability.CreativeMonitorInterceptorDelegate;
import com.ss.android.ugc.aweme.property.CreativeMobSupportExternalInterceptor;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.services.composer.album.AlbumComposerCompat;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.social.track.TrackingContextExtKt$asTrackingContext$1;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS94S1200000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class AVMobServiceImpl implements IAVMobService {
    @Override // com.ss.android.ugc.aweme.services.IAVMobService
    public final void unRegisterMobInterceptor(InterfaceC544340LGj interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        CreativeMonitorInterceptorDelegate creativeMonitorInterceptorDelegate = CreativeMonitorInterceptorDelegate.LIZ;
        if (CreativeMobSupportExternalInterceptor.LIZ()) {
            ((CopyOnWriteArrayList) CreativeMonitorInterceptorDelegate.LIZIZ.getValue()).remove(interceptor);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.IAVMobService
    public final void registerMobInterceptor(InterfaceC544340LGj interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        CreativeMonitorInterceptorDelegate creativeMonitorInterceptorDelegate = CreativeMonitorInterceptorDelegate.LIZ;
        if (CreativeMobSupportExternalInterceptor.LIZ()) {
            Lazy lazy = CreativeMonitorInterceptorDelegate.LIZIZ;
            if (!((CopyOnWriteArrayList) lazy.getValue()).contains(interceptor)) {
                ((CopyOnWriteArrayList) lazy.getValue()).add(interceptor);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.services.IAVMobService
    public final void mobShoot(Creation creation) {
        BizDataCompat bizDataCompat;
        String shootWay;
        String creationId;
        BizDataCompat bizDataCompat2;
        AlbumComposerCompat albumComposerCompat;
        AICreationModel aiCreationModel;
        Intrinsics.checkNotNullParameter(creation, "creation");
        BizData bizData = creation.getBizData();
        String creationId2 = null;
        if (bizData instanceof BizDataCompat) {
            bizDataCompat = (BizDataCompat) bizData;
        } else {
            bizDataCompat = null;
        }
        if (bizDataCompat != null && (aiCreationModel = bizDataCompat.getAiCreationModel()) != null && aiCreationModel.isAICreationProp()) {
            return;
        }
        BizData bizData2 = creation.getBizData();
        if (bizData2 != null) {
            shootWay = bizData2.getShootWay();
        } else {
            shootWay = null;
        }
        if (Intrinsics.areEqual(shootWay, "direct_shoot")) {
            return;
        }
        AlbumComposer album = creation.getAlbum();
        if ((album instanceof AlbumComposerCompat) && (albumComposerCompat = (AlbumComposerCompat) album) != null && albumComposerCompat.getCustomBundle() != null) {
            return;
        }
        BizData bizData3 = creation.getBizData();
        if ((bizData3 instanceof BizDataCompat) && (bizDataCompat2 = (BizDataCompat) bizData3) != null && Intrinsics.areEqual(bizDataCompat2.getDisableShootMob(), Boolean.TRUE)) {
            return;
        }
        BizData bizData4 = creation.getBizData();
        if (bizData4 != null && (creationId = bizData4.getCreationId()) != null && creationId.length() != 0) {
            BizData bizData5 = creation.getBizData();
            if (bizData5 != null) {
                creationId2 = bizData5.getCreationId();
            }
        } else {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (creation.getBizData() != null) {
                BizData bizData6 = creation.getBizData();
                Intrinsics.checkNotNull(bizData6);
                bizData6.setCreationId(string);
            } else {
                creation.setBizData(new BizData(null, null, new LinkedHashMap(), null, new LinkedHashMap(), null, null, null, null, null, null, string, null, new LinkedHashMap(), null, null, new ArrayList(), null, null, null, null, new LinkedHashMap(), null, null, null, null, null, null, null, null, null, null, null, null, null));
            }
            creationId2 = string;
        }
        CreativeMonitorExperiment.LJFF("shoot", new TrackingContextExtKt$asTrackingContext$1(creation), new ALambdaS94S1200000_12(creationId2, creation, this, 38));
    }

    @Override // com.ss.android.ugc.aweme.services.IAVMobService
    public final void creativeEnsureNotReach(Exception e, String msg) {
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(msg, "msg");
        CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
        EnsureManager.ensureNotReachHere(e, msg);
    }

    @Override // com.ss.android.ugc.aweme.services.IAVMobService
    public final void onEventV3(String eventName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        CreativeMonitorExperiment.LJII(eventName, new ALambdaS896S0100000_12(jSONObject, 786));
    }

    @Override // com.ss.android.ugc.aweme.services.IAVMobService
    public final void onEventV3(String eventName, final Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        CreativeMonitorExperiment.LJII(eventName, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.servicimpl.AVMobServiceImpl.onEventV3.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(map);
                return Unit.INSTANCE;
            }
        });
    }
}
