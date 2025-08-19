package com.ss.android.ugc.aweme.interaction.mention.feed.ui.widget.quick;

import X.C1072910duw;
import X.C1072920dux;
import X.C509700Js5;
import Y.ACListenerS61S0100000_24;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.views.MentionTextView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class MentionFeedBottomBasePresenter extends DetailFeedQPresenter<FeedParam> {
    public final C1072910duw a;
    public ImageView b;
    public MentionTextView c;
    public ConstraintLayout d;
    public LinearLayout e;

    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void U() {
        /*
            r5 = this;
            android.widget.LinearLayout r4 = r5.e
            if (r4 != 0) goto L5
            return
        L5:
            com.ss.android.ugc.aweme.feedliveshare.api.service.FlsExpService r0 = com.ss.android.ugc.aweme.feedliveshare.impl.FlsExpServiceImpl.LJIIJ()
            boolean r0 = r0.LIZJ()
            if (r0 == 0) goto L88
            r3 = 0
            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(r3)
            com.ss.android.ugc.aweme.im.service.IImUserActiveService r1 = r0.getUserActiveStatusService()
            if (r1 == 0) goto L86
            X.0duw r0 = r5.a
            androidx.lifecycle.MutableLiveData<X.0dux> r0 = r0.a
            java.lang.Object r0 = r0.getValue()
            X.0dux r0 = (X.C1072920dux) r0
            if (r0 == 0) goto L32
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.LJFF()
            if (r0 == 0) goto L32
            java.lang.String r0 = r0.getSecUid()
            if (r0 != 0) goto L34
        L32:
            java.lang.String r0 = ""
        L34:
            kotlin.Pair r0 = r1.LJIIIIZZ(r0)
            if (r0 == 0) goto L86
            java.lang.Object r0 = r0.getFirst()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
        L44:
            r2 = 2131380872(0x7f0a4a88, float:1.8382045E38)
            if (r0 == 0) goto L69
            android.content.Context r1 = r4.getContext()
            r0 = 2131260902(0x7f0875e6, float:1.8138717E38)
            android.graphics.drawable.Drawable r0 = androidx.core.content.ContextCompat.getDrawable(r1, r0)
            r4.setBackground(r0)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r4, r2)
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            if (r1 == 0) goto L65
            r0 = 2131260917(0x7f0875f5, float:1.8138748E38)
            r1.setImageResource(r0)
        L65:
            r4.setVisibility(r3)
            return
        L69:
            android.content.Context r1 = r4.getContext()
            r0 = 2131260878(0x7f0875ce, float:1.8138668E38)
            android.graphics.drawable.Drawable r0 = androidx.core.content.ContextCompat.getDrawable(r1, r0)
            r4.setBackground(r0)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r4, r2)
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            if (r1 == 0) goto L65
            r0 = 2131260916(0x7f0875f4, float:1.8138746E38)
            r1.setImageResource(r0)
            goto L65
        L86:
            r0 = 0
            goto L44
        L88:
            r3 = 8
            goto L65
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interaction.mention.feed.ui.widget.quick.MentionFeedBottomBasePresenter.U():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MentionFeedBottomBasePresenter(IDetailFeedContext<FeedParam> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.a = (C1072910duw) LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(detailFeedContext, 642)).getValue();
    }

    public static final Map<String, String> T(MentionFeedBottomBasePresenter mentionFeedBottomBasePresenter) {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from", mentionFeedBottomBasePresenter.a.j.LIZ);
        linkedHashMap.put("mention_play_method", mentionFeedBottomBasePresenter.a.j.LIZIZ);
        C1072920dux value = mentionFeedBottomBasePresenter.a.a.getValue();
        if (value != null && value.LJII()) {
            str = "share_feed_bottom_reply_bar";
        } else {
            str = "mention_feed_bottom_reply_bar";
        }
        linkedHashMap.put("enter_method", str);
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        ViewStub viewStub;
        super.onBind(qModel);
        if (hasBind() || (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.qq7)) == null) {
            return;
        }
        viewStub.inflate();
        this.d = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.k4z);
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.qqx);
        this.c = (MentionTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.qq1);
        this.e = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x7p);
        ConstraintLayout constraintLayout = this.d;
        if (constraintLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout, new ACListenerS61S0100000_24(this, 106));
        }
        LinearLayout linearLayout = this.e;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS61S0100000_24(this, 107));
        }
        U();
        ImageView imageView = this.b;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS61S0100000_24(this, 108));
        }
        MutableLiveData<C1072920dux> mutableLiveData = ((C1072910duw) LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(getDetailFeedContext(), 641)).getValue()).a;
        if (mutableLiveData != null) {
            mutableLiveData.observeForever(new C509700Js5(new ALambdaS908S0100000_24(this, 535)));
        }
    }
}
