package com.ss.android.ugc.aweme.challenge.ui.header.widget;

import Y.ACListenerS0S0310000_2;
import Y.ACListenerS16S0200000_2;
import android.net.Uri;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.DescWidget;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.CommerceChallengeTask;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.selection.ISearchTvSelectionService;
import java.text.Bidi;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS110S1200000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class DescWidget extends CommonWidget {
    public final MutableLiveData<Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8871m;

    @Override // X.AbstractC1330370kcC
    public final int LJIILLIIL() {
        return R.layout.__res_0x7f0d063f;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget, X.AbstractC1330370kcC, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1330370kcC
    public final void onPause() {
        super.onPause();
        this.f8871m = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DescWidget(MutableLiveData<Unit> listener) {
        super(0);
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.l = listener;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget
    public final void LJIJJ(final View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Transformations.map(LJIJI().j, AFLambdaS386S0000000_28.get$arr$(16)).observe(getLifecycleOwner(), new Observer() { // from class: X.0kaw
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                boolean booleanValue;
                int i;
                int i2;
                int iDp2px;
                String desc;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                Challenge challenge = (Challenge) obj;
                DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_desc);
                ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h2p);
                DmtTextView dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1_j_res_0x7f0ab77e);
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.myf);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._20p_res_0x7f0abc40);
                DescWidget descWidget = this;
                Intrinsics.checkNotNull(dmtTextView);
                String str = this.LJIJI().r;
                descWidget.getClass();
                C1IUN c1iun = C1IUN.LIZJ;
                ISearchTvSelectionService iSearchTvSelectionServiceK = c1iun.k();
                if (iSearchTvSelectionServiceK != null && iSearchTvSelectionServiceK.enable()) {
                    AsyncService.Companion.from(ISearchService.class).execute(new ALambdaS110S1200000_28(descWidget, dmtTextView, str, 0));
                }
                if (!C1330020kbd.LIZJ(this.LJIJI().b) && C1330020kbd.LJI(challenge)) {
                    booleanValue = ABManager.getInstance().getBooleanValue(true, "remove_challenge_detail_description_title", 31744, true);
                } else {
                    booleanValue = false;
                }
                if (booleanValue && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._20p_res_0x7f0abc40)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                }
                if (C1330020kbd.LIZJ(this.LJIJI().b)) {
                    String desc2 = challenge.getDesc();
                    if (desc2 != null && desc2.length() != 0) {
                        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
                        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6FFFFFF"));
                        dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#C0FFFFFF"));
                    } else {
                        CommerceChallengeTask commerceChallengeTask = challenge.getCommerceChallengeTask();
                        if (commerceChallengeTask != null) {
                            desc = commerceChallengeTask.getDesc();
                        } else {
                            desc = null;
                        }
                        challenge.setDesc(desc);
                    }
                }
                if (TextUtils.isEmpty(challenge.getDesc())) {
                    this.b.setVisibility(8);
                } else {
                    Intrinsics.checkNotNull(challenge);
                    String baikeSchema = challenge.getBaikeSchema();
                    if (baikeSchema != null && baikeSchema.length() != 0) {
                        this.getClass();
                        DescWidget.LJIJJLI(challenge, true);
                        imageView.setVisibility(8);
                        dmtTextView2.setText(this.LJIIZILJ().getString(R.string.__res_0x7f1110fa));
                        ChallengeDetailParam challengeDetailParam = this.LJIJI().b;
                        String desc3 = challenge.getDesc();
                        String challengeName = challenge.getChallengeName();
                        String cid = challenge.getCid();
                        if (!TextUtils.isEmpty(desc3)) {
                            if (C1069280dp5.LIZ(dmtTextView.getContext())) {
                                i2 = -1;
                            } else {
                                i2 = -2;
                            }
                            boolean zBaseIsLeftToRight = new Bidi(desc3, i2).baseIsLeftToRight();
                            C1329600kax.LIZJ(dmtTextView, viewGroup, zBaseIsLeftToRight);
                            String strLIZ = C1329600kax.LIZ(desc3, zBaseIsLeftToRight);
                            if (C1330020kbd.LJII(challenge, challengeDetailParam)) {
                                iDp2px = 0;
                            } else {
                                iDp2px = UnitUtils.dp2px(14.0d) * 2;
                            }
                            int screenWidth = ((int) (UIUtils.getScreenWidth(dmtTextView.getContext()) - UIUtils.dip2Px(dmtTextView.getContext(), 32))) - iDp2px;
                            SpannableString spannableString = new SpannableString(strLIZ);
                            C0XWM c0xwm = new C0XWM(dmtTextView, dmtTextView.getPaint(), screenWidth, "查看详情", 3);
                            C0XWH c0xwh = new C0XWH(cid, challengeName);
                            c0xwh.LIZ = c0xwm;
                            SpannableString spannableStringLIZ = c0xwh.LIZ(spannableString);
                            if (c0xwm.LJ) {
                                dmtTextView2.setVisibility(0);
                            } else {
                                dmtTextView2.setVisibility(8);
                            }
                            if (c0xwh.LIZLLL) {
                                dmtTextView.setText(C0XWC.LIZ(dmtTextView.getContext(), spannableStringLIZ.toString(), challenge.getCid(), challenge.getChallengeName()));
                                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(dmtTextView, ViewOnTouchListenerC1212490hY4.LIZ());
                            } else {
                                dmtTextView.setText(spannableStringLIZ);
                            }
                        }
                        if (dmtTextView2.getVisibility() == 0) {
                            DescWidget descWidget2 = this;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(descWidget2.b, new ACListenerS16S0200000_2(descWidget2, challenge, 337));
                            DescWidget descWidget3 = this;
                            Intrinsics.checkNotNull(imageView);
                            descWidget3.getClass();
                            ISearchTvSelectionService iSearchTvSelectionServiceK2 = c1iun.k();
                            if (iSearchTvSelectionServiceK2 != null && iSearchTvSelectionServiceK2.enable()) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS0S0310000_2(imageView, descWidget3, true, challenge, 1));
                            }
                        }
                    } else {
                        C1329600kax.LIZIZ(this.LJIJI().b, challenge, dmtTextView, viewGroup, dmtTextView2, imageView, view);
                        DescWidget descWidget4 = this;
                        Intrinsics.checkNotNull(imageView);
                        descWidget4.getClass();
                        ISearchTvSelectionService iSearchTvSelectionServiceK3 = c1iun.k();
                        if (iSearchTvSelectionServiceK3 != null && iSearchTvSelectionServiceK3.enable()) {
                            i = 0;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS0S0310000_2(imageView, descWidget4, false, challenge, 1));
                        }
                        this.b.setVisibility(i);
                    }
                    i = 0;
                    this.b.setVisibility(i);
                }
                this.l.setValue(Unit.INSTANCE);
            }
        });
    }

    public static void LJIJJLI(Challenge challenge, boolean z) {
        String str;
        String queryParameter = Uri.parse(Uri.parse(challenge.getBaikeSchema()).getQueryParameter("url")).getQueryParameter("doc_id");
        if (z) {
            str = "challenge_baike_show";
        } else {
            str = "challenge_baike_click";
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "challenge"), TuplesKt.to("tag_id", challenge.getCid()), TuplesKt.to("doc_id", queryParameter), TuplesKt.to("hashtag", challenge.getChallengeName())), "com.ss.android.ugc.aweme.challenge.ui.header.widget.DescWidget", "com.ss.android.ugc.aweme.challenge.ui.header.widget.DescWidget", "sendShowOrClickMob", "(Lcom/ss/android/ugc/aweme/discover/model/Challenge;Z)V", "0");
    }
}
