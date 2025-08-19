package com.ss.android.ugc.aweme.commerce.sdk.card;

import X.C01Y9;
import X.C1027390cjW;
import X.C1030140cnx;
import X.C1030150cny;
import Y.ACListenerS4S0300000_2;
import android.content.Context;
import android.text.Layout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commerce.service.models.DetailPromotion;
import com.ss.android.ugc.aweme.commerce.service.models.PromotionToutiao;
import com.ss.android.ugc.aweme.commerce.service.models.SeckillInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class ECSingleProCardVPAdapter extends PagerAdapter {
    public final ArrayList<View> a;
    public Function2<? super DetailPromotion, ? super Integer, Unit> b;
    public Function1<? super DetailPromotion, Unit> c;
    public final Lazy d;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object object) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(object, "object");
        return view == object;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.a.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final float getPageWidth(int i) {
        if (this.a.size() == 1) {
            return 1.0f;
        }
        return 0.8862069f;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        container.addView(this.a.get(i));
        View view = this.a.get(i);
        Intrinsics.checkNotNullExpressionValue(view, "get(...)");
        return view;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, this.a.get(i));
    }

    public static void LJJ(long j, DuxTextView duxTextView, DuxTextView duxTextView2) {
        String strRelease;
        long j2 = 100;
        String strValueOf = String.valueOf(j / j2);
        long j3 = j % j2;
        if (j3 == 0) {
            strRelease = "";
        } else if (j3 < 10) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(".0");
            sb.append(j3);
            strRelease = StringBuilderCache.release(sb);
        } else {
            long j4 = 10;
            if (j3 % j4 == 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('.');
                sb2.append(j3 / j4);
                strRelease = StringBuilderCache.release(sb2);
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append('.');
                sb3.append(j3);
                strRelease = StringBuilderCache.release(sb3);
            }
        }
        Pair pair = new Pair(strValueOf, strRelease);
        duxTextView.setText((CharSequence) pair.getFirst());
        duxTextView2.setText((CharSequence) pair.getSecond());
    }

    public ECSingleProCardVPAdapter(String enterFrom, DetailPromotion data, Context context) {
        long skuMinPrice;
        SeckillInfo secKillInfo;
        Object objCreateFailure;
        C01Y9 c01y9;
        UrlModel urlModel;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList<>();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(238));
        this.d = lazy;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0765, (ViewGroup) null);
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.uqz);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.uq_);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.qii);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.uqy);
        final DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.f7v);
        final DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.uq__res_0x7f0a883a);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.qoi);
        DuxTextView duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.uq5);
        DuxTextView duxTextView3 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.uq2);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.uq1);
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.uq4);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.dyg);
        List<UrlModel> listLJFF = C1030140cnx.LJFF(data);
        if (listLJFF != null && (urlModel = (UrlModel) CollectionsKt___CollectionsKt.getOrNull(listLJFF, 0)) != null) {
            FrescoHelper.LJIIJJI(urlModel, remoteImageView);
        }
        textView.setText(C1030140cnx.LJI(data));
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
        if (C1030140cnx.LJ(data)) {
            long minPrice = data.getMinPrice();
            Intrinsics.checkNotNull(duxTextView2);
            Intrinsics.checkNotNull(duxTextView3);
            LJJ(minPrice, duxTextView2, duxTextView3);
        } else if (data.getToutiao() != null && C1030140cnx.LIZ(data)) {
            PromotionToutiao toutiao = data.getToutiao();
            if (toutiao != null && (secKillInfo = toutiao.getSecKillInfo()) != null) {
                skuMinPrice = secKillInfo.getSkuMinPrice();
            } else {
                skuMinPrice = 0;
            }
            Intrinsics.checkNotNull(duxTextView2);
            Intrinsics.checkNotNull(duxTextView3);
            LJJ(skuMinPrice, duxTextView2, duxTextView3);
        } else {
            long minPrice2 = data.getMinPrice();
            Intrinsics.checkNotNull(duxTextView2);
            Intrinsics.checkNotNull(duxTextView3);
            LJJ(minPrice2, duxTextView2, duxTextView3);
        }
        try {
            C1030150cny c1030150cny = (C1030150cny) ((Gson) lazy.getValue()).fromJson(data.getAnchorContent(), C1030150cny.class);
            if (c1030150cny != null) {
                String strLIZJ = c1030150cny.LIZJ();
                if (strLIZJ != null && strLIZJ.length() != 0) {
                    textView3.setVisibility(0);
                    textView3.setText(c1030150cny.LIZJ());
                } else {
                    textView3.setVisibility(8);
                }
                String strLIZLLL = c1030150cny.LIZLLL();
                if (strLIZLLL != null && strLIZLLL.length() != 0) {
                    textView4.setVisibility(0);
                    textView4.setText(c1030150cny.LIZLLL());
                } else {
                    textView4.setVisibility(8);
                }
                List<C01Y9> listLIZ = c1030150cny.LIZ();
                String strLIZ = (listLIZ == null || (c01y9 = (C01Y9) CollectionsKt___CollectionsKt.getOrNull(listLIZ, 0)) == null || (strLIZ = c01y9.LIZ()) == null) ? "" : strLIZ;
                boolean zLIZ = C1027390cjW.LIZ(strLIZ);
                boolean zLIZ2 = C1027390cjW.LIZ(c1030150cny.LIZIZ());
                if (!zLIZ && !zLIZ2) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                    objCreateFailure = Unit.INSTANCE;
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                    if (zLIZ) {
                        if (!zLIZ2) {
                            textView2.setVisibility(0);
                            textView2.setText(strLIZ);
                            duxImageView.setVisibility(8);
                            duxTextView.setVisibility(8);
                            objCreateFailure = Unit.INSTANCE;
                        } else {
                            textView2.setVisibility(0);
                            textView2.setText(strLIZ);
                            duxTextView.setText(c1030150cny.LIZIZ());
                            duxTextView.setVisibility(4);
                            objCreateFailure = Boolean.valueOf(TimonTransmit.android_view_View_post(duxTextView, new Runnable() { // from class: X.047F
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Layout layout;
                                    DuxTextView duxTextView4 = duxTextView;
                                    if (duxTextView4 != null && (layout = duxTextView4.getLayout()) != null) {
                                        DuxImageView duxImageView2 = duxImageView;
                                        DuxTextView duxTextView5 = duxTextView;
                                        int lineCount = layout.getLineCount();
                                        if (lineCount > 0) {
                                            if (layout.getEllipsisCount(lineCount - 1) > 0) {
                                                duxImageView2.setVisibility(8);
                                                duxTextView5.setVisibility(8);
                                            } else {
                                                duxImageView2.setVisibility(0);
                                                duxTextView5.setVisibility(0);
                                            }
                                        }
                                    }
                                }
                            }));
                        }
                    } else {
                        textView2.setVisibility(8);
                        duxImageView.setVisibility(8);
                        duxTextView.setVisibility(0);
                        duxTextView.setText(c1030150cny.LIZIZ());
                        objCreateFailure = Unit.INSTANCE;
                    }
                }
            } else {
                textView3.setVisibility(8);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                objCreateFailure = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.car.ecs86", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            textView3.setVisibility(8);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            ILogger.DefaultImpls.e$default(ECLogService.INSTANCE.tag("ECMultiProCardVPAdapter"), "ECMultiProCardVPAdapter cardContent fromJson error", null, 2, null);
        }
        Intrinsics.checkNotNull(viewInflate);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS4S0300000_2(viewInflate, this, data, 61));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS4S0300000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, this, data, 62));
        }
        this.a.add(viewInflate);
    }
}
