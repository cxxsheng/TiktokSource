package com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.block;

import X.C0Z8X;
import X.C1008210cEa;
import X.C1009430cGY;
import X.C10K4;
import X.C1181120gjT;
import X.C21629419e5;
import X.C2227308hI;
import X.C865630Xqo;
import X.C866400Xs3;
import X.C872770Y5o;
import X.C938603ev;
import X.InterfaceC868510XvS;
import X.InterfaceC872790Y5q;
import Y.ACListenerS58S0100000_21;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.absettings.SearchDoubleColumnCardAddCreateTime;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.DoubleColumnExperienceOptimize;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.DualColumnCoverStyleUi;
import com.ss.android.ugc.aweme.exp.SearchCustomImageCacheExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixMultiColumnExperiment;
import com.ss.android.ugc.aweme.settings.SearchDiggAccessibilityFixSettings;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS468S0000000_1;
import kotlin.jvm.internal.AFLambdaS469S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes15.dex */
public class StaggerVideoBottomBlock extends StaggerBottomBlock {
    public CheckableImageView LJIIL;
    public TextView LJIILIIL;
    public View LJIILJJIL;
    public C872770Y5o LJIILL;
    public String LJIILLIIL;
    public p LJIIZILJ;
    public Function1<? super Boolean, Unit> LJIJ;

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.block.StaggerBottomBlock
    public void LJ() {
        this.LJIIIIZZ.setMinLines(2);
        this.LJIIIIZZ.setMaxLines(2);
    }

    public final void LJII() {
        TextView textView = this.LJIILIIL;
        if (textView != null) {
            Lazy lazy = DualColumnCoverStyleUi.LIZ;
            DualColumnCoverStyleUi.LIZJ(textView, AFLambdaS356S0000000_4.get$arr$(231), AFLambdaS468S0000000_1.get$arr$(2));
        }
        CheckableImageView checkableImageView = this.LJIIL;
        if (checkableImageView != null) {
            AFLambdaS356S0000000_4 aFLambdaS356S0000000_4 = AFLambdaS356S0000000_4.get$arr$(232);
            Lazy lazy2 = DualColumnCoverStyleUi.LIZ;
            DualColumnCoverStyleUi.LIZJ(checkableImageView, aFLambdaS356S0000000_4, AFLambdaS469S0000000_4.get$arr$(10));
        }
    }

    public final void LJI() {
        String string;
        Context context;
        int i;
        long diggCount;
        AwemeStatistics statistics;
        View view = this.LJIILJJIL;
        if (view != null && (context = view.getContext()) != null) {
            C872770Y5o c872770Y5o = this.LJIILL;
            if (c872770Y5o != null && c872770Y5o.LJFF()) {
                i = R.string.__res_0x7f110dc7;
            } else {
                i = R.string.__res_0x7f110dc9;
            }
            Object[] objArr = new Object[1];
            Aweme aweme = this.LIZJ;
            if (aweme != null && (statistics = aweme.getStatistics()) != null) {
                diggCount = statistics.getDiggCount();
            } else {
                diggCount = 0;
            }
            objArr[0] = C865630Xqo.LIZ(diggCount);
            string = context.getString(i, objArr);
        } else {
            string = null;
        }
        View view2 = this.LJIILJJIL;
        if (view2 != null) {
            view2.setContentDescription(string);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StaggerVideoBottomBlock(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    @Subscribe
    public final void onVideoEvent(C21629419e5 event) {
        String aid;
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.LIZ.getVisibility() == 0 && event.LIZ == 13) {
            Object obj = event.LIZIZ;
            Aweme aweme = this.LIZJ;
            String aid2 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(obj, aid)) {
                IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                Aweme aweme2 = this.LIZJ;
                if (aweme2 != null) {
                    aid2 = aweme2.getAid();
                }
                Aweme awemeById = iAwemeServiceLJIJI.getAwemeById(aid2);
                if (awemeById != null) {
                    Aweme aweme3 = this.LIZJ;
                    if (aweme3 != null) {
                        aweme3.setUserDigg(awemeById.getUserDigg());
                    }
                    Aweme aweme4 = this.LIZJ;
                    if (aweme4 != null) {
                        aweme4.setStatistics(awemeById.getStatistics());
                    }
                    C872770Y5o c872770Y5o = this.LJIILL;
                    if (c872770Y5o != null) {
                        c872770Y5o.LIZIZ(this.LIZJ);
                    }
                    LJI();
                    View view = this.LJIILJJIL;
                    C872770Y5o c872770Y5o2 = this.LJIILL;
                    boolean z2 = false;
                    if (c872770Y5o2 != null && c872770Y5o2.LJFF()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C1009430cGY.LIZ(view, z);
                    Function1<? super Boolean, Unit> function1 = this.LJIJ;
                    if (function1 != null) {
                        C872770Y5o c872770Y5o3 = this.LJIILL;
                        if (c872770Y5o3 != null && c872770Y5o3.LJFF()) {
                            z2 = true;
                        }
                        function1.invoke(Boolean.valueOf(z2));
                    }
                }
            }
        }
    }

    public void LJFF(Aweme aweme, InterfaceC868510XvS interfaceC868510XvS, InterfaceC872790Y5q interfaceC872790Y5q, String eventType, p pVar) {
        String nickname;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i;
        ConstraintLayout constraintLayout;
        UrlModel avatarThumb;
        boolean zLIZ;
        View view;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LJIIZILJ = pVar;
        this.LJIILLIIL = eventType;
        this.LJ = interfaceC868510XvS;
        this.LIZJ = aweme;
        LIZ(aweme);
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.a8z);
        User author = aweme.getAuthor();
        if (author != null && (avatarThumb = author.getAvatarThumb()) != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(avatarThumb));
            Intrinsics.checkNotNullExpressionValue(lightenImageRequestBuilderLoad, "load(...)");
            User author2 = aweme.getAuthor();
            if (author2 != null && author2.getAvatarThumb() != null) {
                zLIZ = SearchCustomImageCacheExp.LIZ();
            } else {
                zLIZ = false;
            }
            C1008210cEa.LIZ(lightenImageRequestBuilderLoad, zLIZ);
            lightenImageRequestBuilderLoad.LIZLLL(C10K4.LIZ(100));
            lightenImageRequestBuilderLoad.callerId(this.LIZIZ);
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
            if (!DoubleColumnExperienceOptimize.LIZIZ()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, this.LJI);
            }
            if (!SearchDoubleColumnCardAddCreateTime.INSTANCE.isEnable()) {
                ViewGroup.LayoutParams layoutParams2 = smartImageView.getLayoutParams();
                layoutParams2.width = (int) C938603ev.LIZ(16);
                layoutParams2.height = (int) C938603ev.LIZ(16);
                Object parent = smartImageView.getParent();
                if ((parent instanceof ViewGroup) && (view = (View) parent) != null && (layoutParams = view.getLayoutParams()) != null) {
                    layoutParams.width = (int) C938603ev.LIZ(16);
                    layoutParams.height = (int) C938603ev.LIZ(16);
                }
            }
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._w_res_0x7f0a0691);
        User author3 = aweme.getAuthor();
        if (author3 == null || (nickname = author3.getNickname()) == null) {
            nickname = "";
        }
        textView.setText(nickname);
        if (!DoubleColumnExperienceOptimize.LIZIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this.LJI);
        }
        if (SearchDoubleColumnCardAddCreateTime.INSTANCE.isEnable()) {
            Context context = this.LIZ.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String strLIZ = C866400Xs3.LIZ(aweme.getCreateTime() * 1000, context);
            if (strLIZ.length() > 0) {
                TextView textView2 = this.LJII;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
                TextView textView3 = this.LJII;
                if (textView3 != null) {
                    textView3.setText(strLIZ);
                }
            } else {
                TextView textView4 = this.LJII;
                if (textView4 != null) {
                    textView4.setVisibility(8);
                }
            }
        } else {
            TextView textView5 = this.LJII;
            if (textView5 != null) {
                textView5.setVisibility(8);
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.a_9_res_0x7f0a0cbd);
        if (!DoubleColumnExperienceOptimize.LIZIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this.LJI);
        }
        int i2 = this.LJIIJ;
        if (MixMultiColumnExperiment.LIZJ && C0Z8X.LIZ(this.LIZ.getContext()) && (constraintLayout = this.LJIIIZ) != null) {
            constraintLayout.setBackgroundColor(i2);
        }
        this.LJIIL = (CheckableImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.or3);
        this.LJIILIIL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.oa__res_0x7f0a5ff4);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.oa8);
        this.LJIILJJIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            if (DoubleColumnExperienceOptimize.LIZIZ()) {
                i = R.drawable.__res_0x7f08558a;
            } else if (SearchIterationCodeSettings.LIZ()) {
                i = -1;
            } else {
                i = R.drawable.__res_0x7f085589;
            }
            C872770Y5o c872770Y5o = this.LJIILL;
            if (c872770Y5o == null) {
                c872770Y5o = new C872770Y5o(this.LIZ.getContext(), this.LJIIL, this.LJIILIIL, interfaceC872790Y5q, 16, i);
            }
            this.LJIILL = c872770Y5o;
            c872770Y5o.LIZIZ(this.LIZJ);
            C872770Y5o c872770Y5o2 = this.LJIILL;
            if (c872770Y5o2 != null) {
                c872770Y5o2.LJIIJ();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS58S0100000_21(this, 49));
        }
        if (SearchDiggAccessibilityFixSettings.LIZ()) {
            LJI();
        }
        if (SearchIterationCodeSettings.LIZ()) {
            C1181120gjT.LIZ("StaggerVideoBottomBlock", "fixMultiColumnUiDisable");
            return;
        }
        TextView textView6 = this.LJIILIIL;
        if (textView6 == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams3 = textView6.getLayoutParams();
        if (!(layoutParams3 instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) == null) {
            return;
        }
        marginLayoutParams.leftMargin = DuxUnitExtensionKt.dp2px(2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView6, marginLayoutParams);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[bind] setup likeCount leftMargin:");
        sb.append(marginLayoutParams.leftMargin);
        C1181120gjT.LIZ("StaggerVideoBottomBlock", StringBuilderCache.release(sb));
    }
}
