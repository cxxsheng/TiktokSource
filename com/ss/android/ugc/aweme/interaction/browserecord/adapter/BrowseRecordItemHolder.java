package com.ss.android.ugc.aweme.interaction.browserecord.adapter;

import X.C19315810an;
import X.C19391710n2;
import X.C19442610vF;
import X.C19443810vR;
import X.C21629519e6;
import X.InterfaceC1082820eAv;
import X.InterfaceC19437710uS;
import X.InterfaceC19444010vT;
import X.InterfaceC781030Ude;
import Y.ACListenerS37S0200000_24;
import Y.ACListenerS42S0100000_4;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.view.ActiveStatusViewHolderHolder;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseItem;
import com.ss.android.ugc.aweme.interaction.interact.FollowAndMessageBlock;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.relation.view.RelationUserNameBlock;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public class BrowseRecordItemHolder extends RecyclerView.ViewHolder {
    public final LifecycleOwner a;
    public final View b;
    public final String c;
    public final String d;
    public final C19443810vR e;
    public final AvatarImageView f;
    public final TextView g;
    public final TextView h;
    public final FollowUserBtn i;
    public final View j;
    public final ImageView k;
    public final ConstraintLayout l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1082820eAv f10932m;
    public final C19442610vF n;
    public final RelationUserNameBlock o;
    public final String p;
    public InterfaceC19444010vT q;
    public Aweme r;
    public User s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10933t;
    public boolean u;
    public final Lazy v;

    public void i2() {
        ActiveStatusViewHolderHolder activeStatusViewHolderHolderLJ;
        IImUserActiveService userActiveStatusService;
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
        if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (userActiveStatusService = iIMServiceCreateIIMServicebyMonsterPlugin.getUserActiveStatusService()) != null) {
            activeStatusViewHolderHolderLJ = userActiveStatusService.LJ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.ntz), UserActiveFetchScene.SHARE_PULL, this.b.getContext());
        } else {
            activeStatusViewHolderHolderLJ = null;
        }
        this.f10932m = activeStatusViewHolderHolderLJ;
    }

    public final boolean j2() {
        if (this.b.getContext() instanceof FragmentActivity) {
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            Context context = this.b.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            return commentServiceLLLL.LJJII((FragmentActivity) context);
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001a, code lost:
    
        if (X.C1080000e6N.LIZ(r1.getSecUid()) == false) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k2(int r5) {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.profile.model.User r1 = r4.s
            if (r1 != 0) goto L5
            return
        L5:
            X.10vR r0 = r4.e
            boolean r0 = r0.LIZ
            r3 = 0
            r2 = 1
            if (r0 != 0) goto L1c
            if (r5 < 0) goto L56
            r0 = 2
            if (r5 != r0) goto L5d
        L12:
            java.lang.String r0 = r1.getSecUid()
            boolean r0 = X.C1080000e6N.LIZ(r0)
            if (r0 == 0) goto L5d
        L1c:
            r1 = 1
        L1d:
            android.view.View r0 = r4.j
            if (r0 == 0) goto L24
            com.ss.android.ugc.aweme.utils.ViewExtentionKt.LIZIZ(r0, r1)
        L24:
            if (r1 == 0) goto L39
            r0 = 10
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r3 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
        L39:
            android.view.View r1 = r4.itemView
            r0 = 2131411955(0x7f0ac3f3, float:1.844509E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            if (r0 == 0) goto L47
            com.ss.android.ugc.aweme.utils.ViewExKt.updateMarginRight(r0, r3)
        L47:
            android.view.View r1 = r4.itemView
            r0 = 2131400563(0x7f0a9773, float:1.8421983E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            if (r0 == 0) goto L55
            com.ss.android.ugc.aweme.utils.ViewExKt.updateMarginRight(r0, r3)
        L55:
            return
        L56:
            boolean r0 = X.C19315810an.LJIIIZ(r1)
            if (r0 == 0) goto L5d
            goto L12
        L5d:
            r1 = 0
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interaction.browserecord.adapter.BrowseRecordItemHolder.k2(int):void");
    }

    public void h2(BrowseItem browseItem, int i, boolean z) {
        InterfaceC19444010vT interfaceC19444010vT;
        FollowAndMessageBlock followAndMessageBlock;
        String str;
        Intrinsics.checkNotNullParameter(browseItem, "browseItem");
        User user = browseItem.getUser();
        if (user != null) {
            FrescoHelper.LJIIJJI(user.getAvatarLarger(), this.f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS37S0200000_24(user, this, 55));
            this.o.LIZ(user);
            String strLJJIIJ = C19391710n2.LIZIZ.LJJIIJ(browseItem.getUser());
            if ((strLJJIIJ == null || StringsKt__StringsKt.isBlank(strLJJIIJ)) && (strLJJIIJ = browseItem.getSourceLabel()) == null) {
                strLJJIIJ = "";
            }
            if (strLJJIIJ.length() == 0) {
                this.h.setVisibility(8);
            } else {
                this.h.setVisibility(0);
                this.h.setText(strLJJIIJ);
            }
            if (IMProxy.get().getExperimentService().LJJIJIIJI()) {
                C19442610vF c19442610vF = this.n;
                Intrinsics.checkNotNull(c19442610vF, "null cannot be cast to non-null type com.ss.android.ugc.aweme.interaction.interact.FollowAndMessageBlock");
                FollowAndMessageBlock followAndMessageBlock2 = (FollowAndMessageBlock) c19442610vF;
                Aweme aweme = this.r;
                String str2 = this.c;
                if (C21629519e6.LJIJI(aweme)) {
                    str = "close_friends_moment_video_play_list";
                } else {
                    str = this.p;
                }
                followAndMessageBlock2.LIZIZ(aweme, str2, false, str);
            }
            C19442610vF c19442610vF2 = this.n;
            if (c19442610vF2 != null) {
                c19442610vF2.LJ(user);
            }
            this.s = user;
            InterfaceC1082820eAv interfaceC1082820eAv = this.f10932m;
            if (interfaceC1082820eAv != null) {
                interfaceC1082820eAv.LIZIZ(user.getSecUid(), 0, new InterfaceC781030Ude() { // from class: X.10vQ
                    @Override // X.InterfaceC781030Ude
                    public final void LIZ(Pair<Boolean, String> pair) throws Resources.NotFoundException {
                        FollowAndMessageBlock followAndMessageBlock3;
                        C19442610vF c19442610vF3 = this.LIZ.n;
                        if ((c19442610vF3 instanceof FollowAndMessageBlock) && (followAndMessageBlock3 = (FollowAndMessageBlock) c19442610vF3) != null) {
                            followAndMessageBlock3.LIZ(pair.getFirst().booleanValue());
                        }
                    }
                });
            }
            InterfaceC19437710uS interfaceC19437710uS = (InterfaceC19437710uS) this.v.getValue();
            if (interfaceC19437710uS != null) {
                interfaceC19437710uS.LIZIZ(user);
            }
            k2(-1);
        }
        CommentService.LIZ.getClass();
        if (CommentServiceImpl.LLLL().LJLI(this.r, this.s) && this.e.LIZLLL) {
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            User user2 = this.s;
            ImageView mMoreAction = this.k;
            Intrinsics.checkNotNullExpressionValue(mMoreAction, "mMoreAction");
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.q = commentServiceLLLL.LJJIFFI(user2, mMoreAction, context, this.p, null, this.u, new ALambdaS922S0100000_38(this, 550));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.k, new ACListenerS42S0100000_4(this, 383));
            this.k.setVisibility(0);
            C19442610vF c19442610vF3 = this.n;
            if ((!(c19442610vF3 instanceof FollowAndMessageBlock) || (followAndMessageBlock = (FollowAndMessageBlock) c19442610vF3) == null || followAndMessageBlock.z == null) && IMProxy.get().getExperimentService().LJJIJIIJI() && C19315810an.LIZJ(this.s) && (interfaceC19444010vT = this.q) != null) {
                CommentServiceImpl.LLLL().LIZ().getClass();
                interfaceC19444010vT.LIZJ(R.id.bhm);
            }
        } else {
            this.k.setVisibility(8);
        }
        if (z && this.s != null && !this.f10933t) {
            TimonTransmit.android_view_View_postDelayed(this.l, new Runnable() { // from class: X.0dpr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i2;
                    ConstraintLayout constraintLayout = this.a.l;
                    int[] iArr = new int[2];
                    Context context2 = constraintLayout.getContext();
                    if (this.a.j2()) {
                        i2 = R.color.__res_0x7f060040;
                    } else {
                        i2 = R.color.BGInputReverse;
                    }
                    iArr[0] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, i2);
                    iArr[1] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.l.getContext(), R.color.SDQuaternary);
                    ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(constraintLayout, "backgroundColor", iArr);
                    Intrinsics.checkNotNullExpressionValue(objectAnimatorOfInt, "ofInt(...)");
                    objectAnimatorOfInt.setDuration(PageSessionHandleDelay.DEFAULT);
                    objectAnimatorOfInt.setEvaluator(new ArgbEvaluator());
                    objectAnimatorOfInt.start();
                }
            }, 300L);
            this.f10933t = true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:58:0x02b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public BrowseRecordItemHolder(androidx.lifecycle.LifecycleOwner r14, android.view.View r15, java.lang.String r16, java.lang.String r17, X.C19443810vR r18) {
        /*
            Method dump skipped, instructions count: 770
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interaction.browserecord.adapter.BrowseRecordItemHolder.<init>(androidx.lifecycle.LifecycleOwner, android.view.View, java.lang.String, java.lang.String, X.10vR):void");
    }
}
