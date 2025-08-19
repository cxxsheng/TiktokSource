package com.ss.android.ugc.aweme.poi.anchor.category.flavor;

import X.AnonymousClass1689;
import X.C1690690tzM;
import X.C16A6;
import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.poi.anchor.category.CategoryAnchor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CategoryCommentAnchor extends CategoryAnchor {
    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final AnonymousClass1689<C16A6> LJJIZ() {
        final ViewGroup viewGroup = this.a;
        return new AnonymousClass1689<C16A6>(viewGroup) { // from class: X.16AN
            public final ViewGroup a;
            public final ViewGroup b;
            public final DmtTextView c;
            public final ImageView d;
            public final DmtTextView e;
            public final C16AL f;

            @Override // X.AnonymousClass1689
            public final void reset() {
                this.f.LJFF();
                this.a.setVisibility(8);
            }

            public final int LIZ(int i) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.getContext(), i);
            }

            {
                Intrinsics.checkNotNullParameter(viewGroup, "origin");
                this.a = viewGroup;
                this.b = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.t5__res_0x7f0a8427);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.pzr);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                this.c = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.f_9_res_0x7f0a2ce0);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                this.d = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._3p9_res_0x7f0ac0eb);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                this.e = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                this.f = new C16AL(viewGroup);
            }

            @Override // X.AnonymousClass1689
            public final void LIZIZ(AnonymousClass1688 anonymousClass1688) {
                C16A6 state = (C16A6) anonymousClass1688;
                Intrinsics.checkNotNullParameter(state, "state");
                this.f.LIZIZ(C16AJ.LIZ(state.LIZ, C16AY.LJ, 47));
                C16AL c16al = this.f;
                if (c16al instanceof C16AL) {
                    c16al.LIZLLL(false, state.LIZ);
                }
                this.c.setTypeface(Typeface.defaultFromStyle(0));
                Context context = this.a.getContext();
                if (context instanceof FragmentActivity) {
                    CommentService.LIZ.getClass();
                    CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                    FragmentActivity fragmentActivity = (FragmentActivity) context;
                    if (commentServiceLLLL.LJJII(fragmentActivity)) {
                        this.c.setTextColor(LIZ(R.color.__res_0x7f060198));
                        this.d.setImageResource(R.color.__res_0x7f060198);
                        this.e.setTextColor(LIZ(R.color.__res_0x7f060198));
                        return;
                    }
                    if (commentServiceLLLL.LJJIJIL(fragmentActivity)) {
                        this.c.setTextColor(LIZ(R.color.__res_0x7f060095));
                        this.d.setImageResource(R.color.__res_0x7f060095);
                        this.e.setTextColor(LIZ(R.color.__res_0x7f060095));
                        ViewGroup viewGroup2 = this.b;
                        if (viewGroup2 == null) {
                            return;
                        }
                        viewGroup2.setBackgroundResource(R.drawable.__res_0x7f084cdc);
                        C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(viewGroup2);
                        c1317904z0LIZ.LIZ(R.color.__res_0x7f06009d);
                        c1317904z0LIZ.LIZJ();
                        return;
                    }
                    this.c.setTextColor(LIZ(R.color.TextReverse3));
                    this.d.setImageResource(R.color.TextReverse3);
                    this.e.setTextColor(LIZ(R.color.TextReverse3));
                    return;
                }
                this.c.setTextColor(LIZ(R.color.TextReverse3));
                this.d.setImageResource(R.color.TextReverse3);
                this.e.setTextColor(LIZ(R.color.TextReverse3));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor, X.InterfaceC21598119Xs
    public final void onClick(View view) {
        String enterMethodValue;
        VideoItemParams videoItemParams;
        FeedParam feedParamLJJ;
        super.onClick(view);
        String strDl1 = LJJIFFI().dl1();
        Activity activity = this.D;
        if (strDl1 != null && activity != null) {
            if (!Intrinsics.areEqual(this.b, "scan") || (videoItemParams = this.c) == null || (feedParamLJJ = videoItemParams.LJJ()) == null || (enterMethodValue = feedParamLJJ.getEnterMethodValue()) == null) {
                enterMethodValue = "click_comment";
            }
            long currentPosition = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strDl1);
            sb.append("&video_progress=");
            sb.append(currentPosition);
            String strRelease = StringBuilderCache.release(sb);
            long duration = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append("&video_full_time=");
            sb2.append(duration);
            String strRelease2 = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease2);
            sb3.append("&enter_method=");
            sb3.append(enterMethodValue);
            SmartRouter.buildRoute(activity, StringBuilderCache.release(sb3)).open();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoryCommentAnchor(ViewGroup parent, Activity activity, String str) {
        super(parent, activity, str);
        Intrinsics.checkNotNullParameter(parent, "parent");
    }
}
