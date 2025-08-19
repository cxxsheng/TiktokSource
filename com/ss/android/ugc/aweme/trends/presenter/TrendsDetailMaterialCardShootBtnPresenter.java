package com.ss.android.ugc.aweme.trends.presenter;

import X.AbstractC1335090kjo;
import X.C1332480kfb;
import X.C1334860kjR;
import Y.ACListenerS29S0200000_16;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData;
import com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailBaseViewHolder;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.ugc.aweme.TrendsMaterial;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public final class TrendsDetailMaterialCardShootBtnPresenter extends AbstractC1335090kjo<C1334860kjR> {
    public static final Companion i = new Companion();
    public TextView h;

    @Override // X.AbstractC1077990e38
    public final void LJJIIZ() {
        this.h = (TextView) LJJIII(R.id._064_res_0x7f0ab0ac);
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        TextView textView;
        String str;
        TrendsMaterial trendsMaterial = LJJI().LIZ;
        if (!C1332480kfb.LIZ.LIZLLL() || (textView = this.h) == null) {
            return;
        }
        textView.setText(trendsMaterial.buttonText);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS29S0200000_16(this, trendsMaterial, 67));
        String str2 = trendsMaterial.buttonText;
        boolean z = false;
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2) && (str = trendsMaterial.buttonSchema) != null && !StringsKt__StringsKt.isBlank(str)) {
            z = true;
        }
        ViewExtentionKt.LIZIZ(textView, z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrendsDetailMaterialCardShootBtnPresenter(TrendsDetailBaseViewHolder owner, TrendsDetailActivityPageData pageData) {
        super(owner, pageData);
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(pageData, "pageData");
    }

    public static final class Companion {
        /* JADX WARN: Removed duplicated region for block: B:29:0x00c5  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LIZ(android.content.Context r10, java.lang.String r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) throws java.lang.Throwable {
            /*
                r9 = this;
                boolean r0 = r12 instanceof com.ss.android.ugc.aweme.trends.presenter.TrendsDetailMaterialCardShootBtnPresenter$Companion$doSchema$1
                if (r0 == 0) goto Lc5
                r5 = r12
                com.ss.android.ugc.aweme.trends.presenter.TrendsDetailMaterialCardShootBtnPresenter$Companion$doSchema$1 r5 = (com.ss.android.ugc.aweme.trends.presenter.TrendsDetailMaterialCardShootBtnPresenter$Companion$doSchema$1) r5
                int r2 = r5.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto Lc5
                int r2 = r2 - r1
                r5.label = r2
            L12:
                java.lang.Object r1 = r5.result
                java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r5.label
                r7 = 2
                r6 = 0
                r3 = 1
                if (r0 == 0) goto L38
                if (r0 == r3) goto L67
                if (r0 != r7) goto Lcc
                java.lang.Object r11 = r5.L$1
                java.lang.String r11 = (java.lang.String) r11
                java.lang.Object r10 = r5.L$0
                android.content.Context r10 = (android.content.Context) r10
                kotlin.ResultKt.throwOnFailure(r1)
            L2e:
                com.bytedance.router.SmartRoute r0 = com.bytedance.router.SmartRouter.buildRoute(r10, r11)
                r0.open()
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L38:
                kotlin.ResultKt.throwOnFailure(r1)
                X.0jLC r8 = new X.0jLC
                java.lang.String r2 = "handleStartRecordClick"
                java.lang.String r1 = "玩法详情页"
                java.lang.String r0 = "trends_detail_page"
                r8.<init>(r0, r2, r1)
                com.ss.android.ugc.aweme.services.IExternalService$Companion r1 = com.ss.android.ugc.aweme.services.IExternalService.Companion
                r0 = 0
                com.ss.android.ugc.aweme.framework.services.dyext.AsyncService r2 = r1.asyncSpi(r0)
                r2.withDialog(r10)
                r2.setSnapshot(r8)
                kotlin.jvm.internal.ALambdaS896S0100000_12 r1 = new kotlin.jvm.internal.ALambdaS896S0100000_12
                r0 = 1086(0x43e, float:1.522E-42)
                r1.<init>(r2, r0)
                r5.L$0 = r10
                r5.L$1 = r11
                r5.label = r3
                java.lang.Object r3 = com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt.LJIILJJIL(r5, r1)
                if (r3 != r4) goto L78
                return r4
            L67:
                java.lang.Object r11 = r5.L$1
                java.lang.String r11 = (java.lang.String) r11
                java.lang.Object r10 = r5.L$0
                android.content.Context r10 = (android.content.Context) r10
                kotlin.ResultKt.throwOnFailure(r1)
                kotlin.Result r1 = (kotlin.Result) r1
                java.lang.Object r3 = r1.m1875unboximpl()
            L78:
                java.lang.Throwable r8 = kotlin.Result.m1869exceptionOrNullimpl(r3)
                if (r8 == 0) goto Lab
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "AsyncService "
                r1.append(r0)
                java.lang.Class<com.ss.android.ugc.aweme.services.IExternalService> r0 = com.ss.android.ugc.aweme.services.IExternalService.class
                kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
                java.lang.String r0 = r0.getQualifiedName()
                r1.append(r0)
                java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                com.bytedance.ies.ugc.aweme.category.utils.LogLevel r0 = com.bytedance.ies.ugc.aweme.category.utils.LogLevel.VERBOSE
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r0 = "CategoryServices: "
                r1.<init>(r0)
                r1.append(r2)
                java.lang.String r0 = r1.toString()
                com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r8, r0)
            Lab:
                boolean r0 = kotlin.Result.m1872isFailureimpl(r3)
                if (r0 != 0) goto Lb2
                r6 = r3
            Lb2:
                com.ss.android.ugc.aweme.services.IExternalService r6 = (com.ss.android.ugc.aweme.services.IExternalService) r6
                if (r6 == 0) goto L2e
                r5.L$0 = r10
                r5.L$1 = r11
                r5.label = r7
                java.lang.String r0 = "TrendsDetail"
                java.lang.Object r0 = com.bytedance.ies.ugc.aweme.category.utils.ServiceUtilsKt.LIZ(r6, r0, r5)
                if (r0 != r4) goto L2e
                return r4
            Lc5:
                com.ss.android.ugc.aweme.trends.presenter.TrendsDetailMaterialCardShootBtnPresenter$Companion$doSchema$1 r5 = new com.ss.android.ugc.aweme.trends.presenter.TrendsDetailMaterialCardShootBtnPresenter$Companion$doSchema$1
                r5.<init>(r9, r12)
                goto L12
            Lcc:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trends.presenter.TrendsDetailMaterialCardShootBtnPresenter.Companion.LIZ(android.content.Context, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:33:0x00af  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static void LIZIZ(android.content.Context r15, com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData r16, com.ss.ugc.aweme.TrendsMaterial r17, java.lang.String r18) {
            /*
                Method dump skipped, instructions count: 423
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trends.presenter.TrendsDetailMaterialCardShootBtnPresenter.Companion.LIZIZ(android.content.Context, com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData, com.ss.ugc.aweme.TrendsMaterial, java.lang.String):void");
        }
    }
}
