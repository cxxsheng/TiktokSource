package com.ss.android.ugc.aweme.feed.widget.interactwidget;

import X.AbstractC925730a5Y;
import X.C917290Zrw;
import X.C920120ZwV;
import X.C952260amL;
import X.InterfaceC1616790s4A;
import X.InterfaceC917340Zs1;
import Y.AConsumerS109S0100000_22;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.LivePreviewInteractConfig;
import com.bytedance.android.live.base.model.message.ISocialMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.preview.merge.IPreviewClientComponentKey;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.android.uicomponent.DebouncingOnClickListener;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.livesdk.preview.merge.MergeDataContext;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.interactwidget.PreviewInteractGroupWidget;
import com.ss.android.ugc.aweme.feed.widget.interactwidget.PreviewInteractShareWidget;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PreviewInteractShareWidget extends AbstractC925730a5Y implements OnMessageListener {
    public PreviewInteractView o;
    public Disposable p;
    public Aweme q;
    public Disposable r;

    @Override // X.AbstractC925730a5Y, com.bytedance.android.livesdk.preview.merge.IPreviewDynamicWidget
    public final boolean isDefaultPreviewClientComponentOpen(MergeDataContext mergeDataContext, IRoom iRoom) {
        return false;
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC925810a5g
    public final boolean r2(Room room, VHPreviewContext vHPreviewContext) {
        return true;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.ukw;
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.android.livesdk.preview.merge.IPreviewDynamicWidget
    public final String getPreviewClientComponentKey() {
        IPreviewClientComponentKey.INSTANCE.getClass();
        return IPreviewClientComponentKey.LJIILL;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Zh() {
        ALogger.i("PreviewInteractShareWidget", "onStopPreview");
        super.Zh();
        Disposable disposable = this.p;
        if (disposable != null) {
            disposable.dispose();
        }
        this.p = null;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        ALogger.i("PreviewInteractShareWidget", "onViewHolderSelect");
        super.gi();
        LivePreviewInteractConfig livePreviewInteractConfig = PreviewInteractGroupWidget.p;
        C917290Zrw.LIZ(true, this.q, Eh(), "livesdk_preview_stream_share_icon_show", null);
    }

    public final boolean ui() {
        IRoom liveRoom;
        Room room;
        RoomAuthStatus roomAuthStatus;
        Aweme aweme = this.q;
        if (aweme == null || (liveRoom = aweme.getLiveRoom()) == null || (room = AwemeUtilsKt.toRoom(liveRoom)) == null || (roomAuthStatus = room.getRoomAuthStatus()) == null || !roomAuthStatus.isDisableShare()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        PublishSubject publishSubjectOnEvent;
        super.Wh();
        InterfaceC1616790s4A<Boolean> interfaceC1616790s4AZk1 = Eh().Zk1();
        if (interfaceC1616790s4AZk1 != null && (publishSubjectOnEvent = interfaceC1616790s4AZk1.onEvent()) != null) {
            publishSubjectOnEvent.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 536), 201));
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Yh() {
        ALogger.i("PreviewInteractShareWidget", "onStartPreview");
        super.Yh();
        this.p = Eh().fl1().onValueChanged().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 537), 201));
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        ALogger.i("PreviewInteractShareWidget", "unBind");
        this.containerView.setVisibility(8);
        String wsMethod = MessageType.SOCIAL.getWsMethod();
        Intrinsics.checkNotNullExpressionValue(wsMethod, "<get-wsMethod>(...)");
        pi(wsMethod, this);
        String wsMethod2 = MessageType.ROOM_AUTH_INTERVENTION_MESSAGE.getWsMethod();
        Intrinsics.checkNotNullExpressionValue(wsMethod2, "<get-wsMethod>(...)");
        pi(wsMethod2, this);
        this.q = null;
        Disposable disposable = this.r;
        if (disposable != null) {
            disposable.dispose();
        }
        this.r = null;
    }

    public final void vi(HashMap<String, String> map) {
        LivePreviewInteractConfig livePreviewInteractConfig = PreviewInteractGroupWidget.p;
        C917290Zrw.LIZ(true, this.q, Eh(), "livesdk_share", map);
    }

    public final void wi(long j) {
        TextView interactText;
        String string;
        PreviewInteractView previewInteractView = this.o;
        if (previewInteractView != null && (interactText = previewInteractView.getInteractText()) != null) {
            Long lValueOf = Long.valueOf(j);
            if (lValueOf != null && lValueOf.longValue() != 0) {
                if (lValueOf.longValue() < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                    string = lValueOf.toString();
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C952260amL.LIZ(Double.valueOf((lValueOf.longValue() * 1.0d) / 1000)));
                    sb.append((char) 19975);
                    string = StringBuilderCache.release(sb);
                }
            } else {
                Context context = this.context;
                if (context != null) {
                    string = context.getString(R.string.__res_0x7f115371);
                } else {
                    string = null;
                }
            }
            interactText.setText(string);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(final Room room) {
        PreviewInteractView previewInteractView;
        long shareCount;
        C920120ZwV c920120ZwV;
        ALogger.i("PreviewInteractShareWidget", "onBind");
        VHPreviewContext vHPreviewContextEh = Eh();
        Aweme aweme = null;
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null) {
            aweme = c920120ZwV.x2;
        }
        this.q = aweme;
        this.containerView.setVisibility(0);
        ViewGroup viewGroup = this.containerView;
        if ((viewGroup instanceof PreviewInteractView) && (previewInteractView = (PreviewInteractView) viewGroup) != null) {
            this.o = previewInteractView;
            SmartImageView interactIcon = previewInteractView.getInteractIcon();
            if (interactIcon != null) {
                interactIcon.setImageDrawable(ContextCompat.getDrawable(this.context, R.drawable.__res_0x7f0828e5));
            }
            if (room != null) {
                shareCount = room.getShareCount();
            } else {
                shareCount = 0;
            }
            wi(shareCount);
            PreviewInteractView previewInteractView2 = this.o;
            if (previewInteractView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(previewInteractView2, new DebouncingOnClickListener() { // from class: X.0Zs4
                    @Override // com.bytedance.android.uicomponent.DebouncingOnClickListener
                    public final void LIZ(View view) {
                        Room room2;
                        if (this.ui()) {
                            ALogger.i("PreviewInteractShareWidget", "click room auth false");
                            return;
                        }
                        if (!AccountProxyService.userService().isLogin()) {
                            AccountProxyService.showLogin(this.context, "live_preview_share", "live_preview_share");
                            return;
                        }
                        DataCenter dataCenter = this.dataCenter;
                        if (dataCenter != null && (room2 = DataCenterExtensionsKt.room(dataCenter)) != null) {
                            LivePreviewInteractConfig livePreviewInteractConfig = PreviewInteractGroupWidget.p;
                            PreviewInteractShareWidget previewInteractShareWidget = this;
                            C917290Zrw.LIZ(true, previewInteractShareWidget.q, previewInteractShareWidget.Eh(), "livesdk_share_icon_click", MapsKt__MapsKt.hashMapOf(TuplesKt.to("action_stream_type", "preview_stream")));
                            Activity activityLIZ = C1295704vQ.LIZ(this.context);
                            if (activityLIZ != null) {
                                final PreviewInteractShareWidget previewInteractShareWidget2 = this;
                                final Room room3 = room;
                                Lazy lazy = ServiceCache.LIZ;
                                ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, true)).getLiveService();
                                if (liveService != null) {
                                    liveService.openShareDialog(activityLIZ, activityLIZ, previewInteractShareWidget2.dataCenter, room2, new C07RV() { // from class: X.0Zs5
                                        @Override // X.C07RV
                                        public final void LIZJ() {
                                        }

                                        @Override // X.C07RV
                                        public final void onFail() {
                                        }

                                        @Override // X.C07RV
                                        public final void LIZ(Disposable disposable) {
                                            Disposable disposable2 = previewInteractShareWidget2.r;
                                            if (disposable2 != null) {
                                                disposable2.dispose();
                                            }
                                            previewInteractShareWidget2.r = disposable;
                                        }

                                        @Override // X.C07RV
                                        public final void onSuccess(String str, String str2) {
                                            LIZIZ(str, str2, null);
                                        }

                                        @Override // X.C07RV
                                        public final void LIZIZ(String str, String str2, Map<String, ? extends List<String>> map) {
                                            List listFilterNotNull;
                                            boolean z;
                                            String str3;
                                            String str4;
                                            String str5;
                                            String str6;
                                            String str7 = str;
                                            Room room4 = room3;
                                            if (room4 != null) {
                                                PreviewInteractShareWidget previewInteractShareWidget3 = previewInteractShareWidget2;
                                                room4.setShareCount(room4.getShareCount() + 1);
                                                previewInteractShareWidget3.wi(room4.getShareCount());
                                            }
                                            C922050Zzc unRecyclableData = previewInteractShareWidget2.getUnRecyclableData();
                                            if (unRecyclableData != null) {
                                                unRecyclableData.LJIILLIIL = true;
                                            }
                                            PreviewInteractShareWidget previewInteractShareWidget4 = previewInteractShareWidget2;
                                            previewInteractShareWidget4.getClass();
                                            char c = 0;
                                            String str8 = "";
                                            if (map != null) {
                                                List<String> list = map.get("to_user_ids");
                                                List listFilterNotNull2 = null;
                                                if (list != null) {
                                                    listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list);
                                                } else {
                                                    listFilterNotNull = null;
                                                }
                                                List<String> list2 = map.get("conversation_ids");
                                                if (list2 != null) {
                                                    listFilterNotNull2 = CollectionsKt___CollectionsKt.filterNotNull(list2);
                                                }
                                                if (listFilterNotNull != null && !listFilterNotNull.isEmpty()) {
                                                    z = false;
                                                } else {
                                                    z = true;
                                                }
                                                if (!z) {
                                                    for (Object obj : listFilterNotNull) {
                                                        Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
                                                        Pair[] pairArr = new Pair[4];
                                                        pairArr[c] = TuplesKt.to("action_stream_type", "preview_stream");
                                                        pairArr[1] = TuplesKt.to("to_user_id", obj);
                                                        if (str7 == null) {
                                                            str5 = "";
                                                        } else {
                                                            str5 = str7;
                                                        }
                                                        pairArr[2] = TuplesKt.to("share_platform", str5);
                                                        if (str2 == null) {
                                                            str6 = "";
                                                        } else {
                                                            str6 = str2;
                                                        }
                                                        pairArr[3] = TuplesKt.to("share_type", str6);
                                                        previewInteractShareWidget4.vi(MapsKt__MapsKt.hashMapOf(pairArr));
                                                        c = 0;
                                                    }
                                                }
                                                if (listFilterNotNull2 != null && !listFilterNotNull2.isEmpty()) {
                                                    for (Object obj2 : listFilterNotNull2) {
                                                        Intrinsics.checkNotNullExpressionValue(obj2, "next(...)");
                                                        Pair[] pairArr2 = new Pair[4];
                                                        pairArr2[0] = TuplesKt.to("action_stream_type", "preview_stream");
                                                        pairArr2[1] = TuplesKt.to("conversation_id", obj2);
                                                        if (str7 == null) {
                                                            str3 = "";
                                                        } else {
                                                            str3 = str7;
                                                        }
                                                        pairArr2[2] = TuplesKt.to("share_platform", str3);
                                                        if (str2 == null) {
                                                            str4 = "";
                                                        } else {
                                                            str4 = str2;
                                                        }
                                                        pairArr2[3] = TuplesKt.to("share_type", str4);
                                                        previewInteractShareWidget4.vi(MapsKt__MapsKt.hashMapOf(pairArr2));
                                                    }
                                                }
                                                if (listFilterNotNull == null || listFilterNotNull.isEmpty()) {
                                                    if (listFilterNotNull2 == null || listFilterNotNull2.isEmpty()) {
                                                        Pair[] pairArr3 = new Pair[3];
                                                        pairArr3[0] = TuplesKt.to("action_stream_type", "preview_stream");
                                                        if (str7 == null) {
                                                            str7 = "";
                                                        }
                                                        pairArr3[1] = TuplesKt.to("share_platform", str7);
                                                        if (str2 != null) {
                                                            str8 = str2;
                                                        }
                                                        pairArr3[2] = TuplesKt.to("share_type", str8);
                                                        previewInteractShareWidget4.vi(MapsKt__MapsKt.hashMapOf(pairArr3));
                                                        return;
                                                    }
                                                    return;
                                                }
                                                return;
                                            }
                                            Pair[] pairArr4 = new Pair[3];
                                            pairArr4[0] = TuplesKt.to("action_stream_type", "preview_stream");
                                            if (str7 == null) {
                                                str7 = "";
                                            }
                                            pairArr4[1] = TuplesKt.to("share_platform", str7);
                                            if (str2 != null) {
                                                str8 = str2;
                                            }
                                            pairArr4[2] = TuplesKt.to("share_type", str8);
                                            previewInteractShareWidget4.vi(MapsKt__MapsKt.hashMapOf(pairArr4));
                                        }
                                    });
                                }
                            }
                        }
                    }
                });
            }
            String wsMethod = MessageType.SOCIAL.getWsMethod();
            Intrinsics.checkNotNullExpressionValue(wsMethod, "<get-wsMethod>(...)");
            Jg(wsMethod, this);
            String wsMethod2 = MessageType.ROOM_AUTH_INTERVENTION_MESSAGE.getWsMethod();
            Intrinsics.checkNotNullExpressionValue(wsMethod2, "<get-wsMethod>(...)");
            Jg(wsMethod2, this);
            if (ui()) {
                ALogger.i("PreviewInteractShareWidget", "onBind room auth false");
                ViewGroup viewGroup2 = this.containerView;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(8);
                    return;
                }
                return;
            }
            ALogger.i("PreviewInteractShareWidget", "onBind room auth true");
            ViewGroup viewGroup3 = this.containerView;
            if (viewGroup3 == null) {
                return;
            }
            viewGroup3.setVisibility(0);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        IRoom liveRoom;
        Room room;
        RoomAuthStatus roomAuthStatus;
        long shareCount;
        IRoom liveRoom2;
        Room room2;
        ALogger.i("PreviewInteractShareWidget", "onMessage");
        if (iMessage instanceof ISocialMessage) {
            if (ui()) {
                ALogger.i("PreviewInteractShareWidget", "onMessage ISocialMessage room auth false");
                return;
            }
            long jLJIIZILJ = ((ISocialMessage) iMessage).LJIIZILJ();
            Aweme aweme = this.q;
            if (aweme != null && (liveRoom2 = aweme.getLiveRoom()) != null && (room2 = AwemeUtilsKt.toRoom(liveRoom2)) != null) {
                if (room2.getShareCount() >= jLJIIZILJ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("room shareCount = ");
                    sb.append(room2.getShareCount());
                    sb.append(", serverCount = ");
                    sb.append(jLJIIZILJ);
                    ALogger.i("PreviewInteractShareWidget", StringBuilderCache.release(sb));
                    return;
                }
                room2.setShareCount(jLJIIZILJ);
                shareCount = room2.getShareCount();
            } else {
                shareCount = 0;
            }
            wi(shareCount);
            return;
        }
        if (iMessage instanceof InterfaceC917340Zs1) {
            InterfaceC917340Zs1 interfaceC917340Zs1 = (InterfaceC917340Zs1) iMessage;
            if (Intrinsics.areEqual(interfaceC917340Zs1.getName(), "room_auth_share")) {
                long status = interfaceC917340Zs1.getStatus();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onMessage IRoomAuthInterventionVerifyMessage room auth status = ");
                sb2.append(status);
                ALogger.i("PreviewInteractShareWidget", StringBuilderCache.release(sb2));
                Aweme aweme2 = this.q;
                if (aweme2 != null && (liveRoom = aweme2.getLiveRoom()) != null && (room = AwemeUtilsKt.toRoom(liveRoom)) != null && (roomAuthStatus = room.getRoomAuthStatus()) != null) {
                    roomAuthStatus.showShare = (int) status;
                    if (!roomAuthStatus.isDisableShare()) {
                        ViewGroup viewGroup = this.containerView;
                        if (viewGroup != null) {
                            viewGroup.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    ViewGroup viewGroup2 = this.containerView;
                    if (viewGroup2 != null) {
                        viewGroup2.setVisibility(8);
                    }
                }
            }
        }
    }
}
