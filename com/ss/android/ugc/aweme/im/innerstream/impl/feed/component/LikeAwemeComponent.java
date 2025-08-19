package com.ss.android.ugc.aweme.im.innerstream.impl.feed.component;

import X.C0XNL;
import X.C1712620uYj;
import X.C1729600v07;
import X.C1731950v3u;
import X.C1745320vPT;
import X.C559490LqC;
import X.C568800MCl;
import X.InterfaceC530100Kjt;
import X.InterfaceC559400Lq3;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.OPERATION_TYPE;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.im.innerstream.impl.feed.IMDetailFeedContextImpl;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.exview.ImImageView;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class LikeAwemeComponent implements InterfaceC559400Lq3, InterfaceC530100Kjt {
    public final ImImageView LIZ;
    public final IMDetailFeedContextImpl LIZIZ;

    @Override // X.InterfaceC559400Lq3
    public final void LIZJ() {
        if (this.LIZIZ.LJII()) {
            LIZLLL(new ALambdaS897S0100000_13(this, 472));
        } else {
            LIZIZ(this.LIZIZ.LJIIIIZZ(), this.LIZIZ.LJIIL(), false);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZ, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.innerstream.impl.feed.component.LikeAwemeComponent$setDiggOnClick$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, LikeAwemeComponent$setDiggOnClick$1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(LikeAwemeComponent$setDiggOnClick$1 likeAwemeComponent$setDiggOnClick$1, View view) {
                String simpleName;
                likeAwemeComponent$setDiggOnClick$1.getClass();
                C559490LqC.LIZIZ(10L);
                if (likeAwemeComponent$setDiggOnClick$1.a.LIZIZ.LJII()) {
                    LikeAwemeComponent likeAwemeComponent = likeAwemeComponent$setDiggOnClick$1.a;
                    likeAwemeComponent.LIZLLL(new ALambdaS897S0100000_13(likeAwemeComponent, 473));
                } else {
                    LikeAwemeComponent likeAwemeComponent2 = likeAwemeComponent$setDiggOnClick$1.a;
                    likeAwemeComponent2.LJ(likeAwemeComponent2.LIZIZ.LJIIL());
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(likeAwemeComponent$setDiggOnClick$1.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.inn15.im.f.com3.LikeAwemeComponent$setDiggOnClick$1", "com_ss_android_ugc_aweme_im_innerstream_impl_feed_component_LikeAwemeComponent$setDiggOnClick$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    @Override // X.InterfaceC530100Kjt
    public final void LIZ(Message message) {
        Long lValueOf;
        Long lValueOf2 = null;
        if (message != null) {
            lValueOf = Long.valueOf(message.getMsgId());
        } else {
            lValueOf = null;
        }
        Message messageLJIIL = this.LIZIZ.LJIIL();
        if (messageLJIIL != null) {
            lValueOf2 = Long.valueOf(messageLJIIL.getMsgId());
        }
        if (Intrinsics.areEqual(lValueOf, lValueOf2)) {
            LIZIZ(this.LIZIZ.LJIIIIZZ(), message, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(final Function1<? super Message, Unit> function1) {
        Message messageLJIIL = this.LIZIZ.LJIIL();
        if (messageLJIIL != null) {
            C1745320vPT.LIZ().LJ(CollectionsKt__CollectionsKt.arrayListOf(Long.valueOf(messageLJIIL.getMsgId())), "LikeAwemeComponent.loadLatestMsg", new IRequestListener<List<? extends Message>>() { // from class: X.0Ehw
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    IMLog.LIZJ("refreshDiggState:can't find target message");
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(List<? extends Message> list) {
                    Long lValueOf;
                    Object objFirstOrNull;
                    Message message;
                    List<? extends Message> list2 = list;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("find target message: ");
                    if (list2 != null && (message = (Message) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
                        lValueOf = Long.valueOf(message.getMsgId());
                    } else {
                        lValueOf = null;
                    }
                    sb.append(lValueOf);
                    IMLog.i(StringBuilderCache.release(sb));
                    if (list2 != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list2)) != null) {
                        function1.invoke(objFirstOrNull);
                    }
                }
            });
        }
    }

    public final void LJ(Message message) {
        boolean zIsSelected;
        String str;
        OPERATION_TYPE operation_type;
        String str2;
        ImImageView imImageView = this.LIZ;
        if (imImageView != null) {
            zIsSelected = imImageView.isSelected();
        } else {
            zIsSelected = false;
        }
        ImImageView imImageView2 = this.LIZ;
        if (imImageView2 != null) {
            imImageView2.setSelected(!zIsSelected);
        }
        if (message != null && C1729600v07.LJJJIL(message)) {
            str = "pic";
        } else {
            str = UGCMonitor.TYPE_VIDEO;
        }
        if (zIsSelected) {
            operation_type = OPERATION_TYPE.REMOVE_PROPERTY_ITEM;
        } else {
            operation_type = OPERATION_TYPE.ADD_PROPERTY_ITEM;
        }
        C1712620uYj.LIZJ(operation_type, "[爱心]", message, "chat_video_detail", "im_message_bottom_reply_bar", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", "chat_video_detail"), TuplesKt.to("fast_reply_type", "like"), TuplesKt.to("reply_message_type", str)));
        int iLJIIIIZZ = this.LIZIZ.LJIIIIZZ();
        if (zIsSelected) {
            str2 = "like_cancel";
        } else {
            str2 = "like_button";
        }
        C1731950v3u.LIZIZ(iLJIIIIZZ, str2);
    }

    public LikeAwemeComponent(ImImageView mDiggIv, IMDetailFeedContextImpl imContext) {
        Intrinsics.checkNotNullParameter(mDiggIv, "mDiggIv");
        Intrinsics.checkNotNullParameter(imContext, "imContext");
        this.LIZ = mDiggIv;
        this.LIZIZ = imContext;
    }

    public final void LIZIZ(int i, Message message, boolean z) {
        boolean zIsSelected;
        ImImageView imImageView;
        ImImageView imImageView2 = this.LIZ;
        if (imImageView2 != null) {
            zIsSelected = imImageView2.isSelected();
        } else {
            zIsSelected = false;
        }
        if (message != null) {
            this.LIZ.setSelected(C1712620uYj.LIZIZ(C568800MCl.LIZLLL(), message));
            if (!zIsSelected && (imImageView = this.LIZ) != null && imImageView.isSelected() && z) {
                C1731950v3u.LIZIZ(i, "quick_click_like");
                return;
            }
            return;
        }
        this.LIZ.setSelected(false);
    }
}
