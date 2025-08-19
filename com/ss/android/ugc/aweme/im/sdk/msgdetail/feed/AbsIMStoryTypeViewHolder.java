package com.ss.android.ugc.aweme.im.sdk.msgdetail.feed;

import X.C0KV4;
import X.C1345300l0H;
import X.C14HE;
import X.C1671330tU8;
import X.C1671340tU9;
import X.C1723450uqC;
import X.C1729600v07;
import X.C1731290v2q;
import X.C1746020vQb;
import X.C1748690vUu;
import X.C1752010vaG;
import X.C1754270vdu;
import X.C20433414qf;
import X.C574620MYv;
import X.C832690Wem;
import X.C832710Weo;
import X.C920003bv;
import X.ViewOnLayoutChangeListenerC832880Wf5;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.OPERATION_TYPE;
import com.bytedance.im.core.utils.MsgExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.drawee.view.SimpleDraweeView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.common.widget.DiggLayout;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeExtension;
import com.ss.android.ugc.aweme.im.abtest.ABIMUnifyBottomInputSetting;
import com.ss.android.ugc.aweme.im.abtest.IMStoryDetailLayoutFixSetting;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImMediaVideoOptExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.MessageExtKt;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.download.StoryMediaDownloadController;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public abstract class AbsIMStoryTypeViewHolder {
    public final VideoViewHolderProducerParams a;
    public final String b;
    public Message c;
    public final Context d;
    public BaseContent e;
    public Aweme f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10772m;
    public final Lazy n;
    public final Lazy o;
    public StoryMediaDownloadController p;
    public final View q;

    public boolean LIZIZ() {
        return this instanceof IMPlogImageFeedViewHolder;
    }

    public SimpleDraweeView LJFF() {
        return null;
    }

    public abstract int LJI();

    public void LJIIJ(String downloadUrl, String str) {
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
    }

    public void LJIIJJI() {
    }

    public void LJIIL() {
    }

    public void LJIILIIL() {
    }

    public void LJIILJJIL() {
    }

    public void LJIILL() {
    }

    public void LJIILLIIL() {
    }

    public boolean LJIIZILJ() {
        return false;
    }

    public void unBind() {
    }

    public void LJIIIZ() {
        LJIJ(true);
    }

    public final int LJII() {
        return ((Number) this.n.getValue()).intValue();
    }

    public boolean LIZJ() {
        Message message;
        if (C1746020vQb.LIZ(this.e)) {
            return false;
        }
        Message message2 = this.c;
        if ((message2 == null || message2.getMsgType() != 27) && ((message = this.c) == null || message.getMsgType() != 30)) {
            return false;
        }
        return true;
    }

    public void LJIIIIZZ() {
        int iLJFF;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        FrameLayout.LayoutParams layoutParams3;
        FrameLayout.LayoutParams layoutParams4;
        FrameLayout.LayoutParams layoutParams5;
        int i = C14HE.LJIIL;
        int iLIZ = 0;
        if (C920003bv.LIZ.LJJ()) {
            iLJFF = 0;
        } else {
            iLJFF = C14HE.LJFF(this.d);
        }
        View view = (View) this.h.getValue();
        ViewGroup.LayoutParams layoutParams6 = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams5 = (FrameLayout.LayoutParams) layoutParams) != null) {
            layoutParams5.bottomMargin = iLJFF;
        }
        if (C14HE.LJIIJJI() == 0) {
            iLIZ = C1345300l0H.LIZ();
        }
        View view2 = (View) this.i.getValue();
        if (view2 != null) {
            layoutParams2 = view2.getLayoutParams();
        } else {
            layoutParams2 = null;
        }
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams4 = (FrameLayout.LayoutParams) layoutParams2) != null) {
            layoutParams4.topMargin = iLIZ;
        }
        View view3 = (View) this.j.getValue();
        if (view3 != null) {
            layoutParams6 = view3.getLayoutParams();
        }
        if ((layoutParams6 instanceof FrameLayout.LayoutParams) && (layoutParams3 = (FrameLayout.LayoutParams) layoutParams6) != null) {
            layoutParams3.topMargin = iLIZ;
        }
        View view4 = (View) this.g.getValue();
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view4, new View.OnLongClickListener() { // from class: X.051z
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view5) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view5);
                    }
                    OperateMonitor.onLongClick(view5, ViewOnLongClickListenerC13292051z.class.getName());
                    return LIZ(this, view5);
                }

                public static boolean LIZ(ViewOnLongClickListenerC13292051z viewOnLongClickListenerC13292051z, View view5) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(viewOnLongClickListenerC13292051z.toString());
                            sb.append(',');
                            if (view5 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view5.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.msg3.f.AbsIMStoryTypeViewHolder$initView$1", "com_ss_android_ugc_aweme_im_sdk_msgdetail_feed_AbsIMStoryTypeViewHolder$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    viewOnLongClickListenerC13292051z.a.LJIIIZ();
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
    }

    public void onDestroy() {
        View view = (View) this.g.getValue();
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view, null);
        }
        StoryMediaDownloadController storyMediaDownloadController = this.p;
        if (storyMediaDownloadController != null) {
            storyMediaDownloadController.LJ = null;
            if (ImMediaVideoOptExperiment.LIZ()) {
                String str = C0KV4.LIZ;
                String strLIZJ = C1752010vaG.LIZJ(storyMediaDownloadController.LIZJ);
                if (strLIZJ != null) {
                    boolean zLIZIZ = C0KV4.LIZIZ(strLIZJ);
                    IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ch-test removeDownloadListener downloading ");
                    sb.append(zLIZIZ);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    if (zLIZIZ) {
                        PlatformAbility.LIZIZ.getDownload().LIZ(strLIZJ, C0KV4.LIZIZ);
                    }
                }
            }
            storyMediaDownloadController.LJFF = null;
        }
        this.p = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x014e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() {
        /*
            Method dump skipped, instructions count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder.LIZLLL():void");
    }

    public void LJIJ(boolean z) {
        if (!LIZIZ()) {
            return;
        }
        AwemeExtension.LJIIJ(this.f, z);
        MessageExtKt.LJIIJJI(this.f, this.c, "edit_media_detail", false);
        if (C1746020vQb.LIZ(this.e)) {
            return;
        }
        C1671330tU8 c1671330tU8 = C1671330tU8.LIZ;
        Context context = this.d;
        VideoViewHolderProducerParams videoViewHolderProducerParams = this.a;
        C1671340tU9 c1671340tU9 = new C1671340tU9(context, videoViewHolderProducerParams.LJ, null, videoViewHolderProducerParams.LJIIIIZZ, this.a.LIZLLL.getFeedParamP(), "AbsIMStoryTypeViewHolder", videoViewHolderProducerParams.LJI.LIZ(), this.f, LJII() / 2.0f, LJII() / 2.0f, null, 9380);
        c1671330tU8.getClass();
        C1671330tU8.LIZ(c1671340tU9);
    }

    public void LIZ(Message msg, BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.c = msg;
        if (baseContent == null) {
            if (C1731290v2q.LJIIJJI(msg)) {
                baseContent = C574620MYv.LJ(msg);
            } else {
                baseContent = C1754270vdu.LIZIZ().LJLIL(msg, true);
            }
        }
        this.e = baseContent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbsIMStoryTypeViewHolder(View view, VideoViewHolderProducerParams params) throws Throwable {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = params;
        this.b = "IMPictureDetail";
        Context context = view.getContext();
        Intrinsics.checkNotNull(context);
        this.d = context;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS865S0100000_34(this, 918));
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS865S0100000_34(this, 921));
        this.i = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS865S0100000_34(this, 917));
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS865S0100000_34(this, 916));
        this.k = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS865S0100000_34(this, 922));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 915));
        this.f10772m = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 914));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 920));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 919));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), LJI(), (ViewGroup) view, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.q = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (((Boolean) IMStoryDetailLayoutFixSetting.LIZ.getValue()).booleanValue()) {
            C832690Wem c832690Wem = C832690Wem.LIZ;
            Fragment fragment = params.LJ;
            c832690Wem.getClass();
            if (fragment != null) {
                view.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC832880Wf5(fragment, view));
                fragment.getLifecycle().addObserver(new C832710Weo(fragment));
            }
        }
        if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0uxy
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    LifecycleOwner lifecycleOwner2;
                    Lifecycle lifecycle2;
                    ((LinkedHashMap) C562450Luy.LIZIZ).clear();
                    Log.INSTANCE.d("im_prop_shoot_ent", "onExitDetailPage LifecycleObserver onDestroy ");
                    Object obj = this.a.d;
                    if ((obj instanceof LifecycleOwner) && (lifecycleOwner2 = (LifecycleOwner) obj) != null && (lifecycle2 = lifecycleOwner2.getLifecycle()) != null) {
                        lifecycle2.removeObserver(this);
                    }
                }
            });
        }
    }

    public void LJ(float f, float f2) {
        String conversationId;
        DiggLayout diggLayout;
        String str;
        Message message = this.c;
        if (message != null && MsgExtKt.LIZIZ(message)) {
            return;
        }
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        Message message2 = this.c;
        if (message2 != null) {
            conversationId = message2.getConversationId();
        } else {
            conversationId = null;
        }
        if (!ConversationExtKt.LLJJIJIL(c20433414qfLIZ.LJII(conversationId)) && (diggLayout = (DiggLayout) this.l.getValue()) != null) {
            diggLayout.LIZIZ(f, f2);
            Message message3 = this.c;
            if (message3 != null) {
                if (ABIMUnifyBottomInputSetting.LIZ()) {
                    Message message4 = this.c;
                    if (!C1748690vUu.LIZ(C1731290v2q.LIZ(this.d, message4, null)) && message4 != null && (C1729600v07.LJJJIL(message4) || C1729600v07.LJJJJ(message4))) {
                        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                        OPERATION_TYPE operation_type = OPERATION_TYPE.ADD_PROPERTY_ITEM;
                        Pair[] pairArr = new Pair[3];
                        pairArr[0] = TuplesKt.to("enter_from", "chat_video_detail");
                        pairArr[1] = TuplesKt.to("fast_reply_type", "like");
                        Message message5 = this.c;
                        if (message5 != null && C1729600v07.LJJJIL(message5)) {
                            str = "pic";
                        } else {
                            str = UGCMonitor.TYPE_VIDEO;
                        }
                        pairArr[2] = TuplesKt.to("reply_message_type", str);
                        iChatRoomServiceLIZIZ.LJIJJLI(operation_type, message3, "chat_video_detail", "im_message_bottom_reply_bar", MapsKt__MapsKt.mutableMapOf(pairArr));
                        return;
                    }
                }
                C1754270vdu.LIZIZ().LJIJJLI(OPERATION_TYPE.ADD_PROPERTY_ITEM, message3, "im_item_play_page", "im_feed_bottom_reply_bar", null);
            }
        }
    }
}
