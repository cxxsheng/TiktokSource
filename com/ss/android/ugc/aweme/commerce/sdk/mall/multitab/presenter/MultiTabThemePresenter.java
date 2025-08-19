package com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.presenter;

import X.C0N5Y;
import X.C0N61;
import X.C0NHX;
import X.C0NIQ;
import X.C584300Mp7;
import X.C592500N5p;
import X.C594480NDf;
import X.C616680O0p;
import X.InterfaceC584600Mpb;
import Y.AObjectS152S0100000_14;
import android.graphics.drawable.Animatable;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.shopping.api.mall.model.SkinConfig;
import com.bytedance.android.shopping.api.mall.model.SkinConfigStyle;
import com.bytedance.android.shopping.api.mall.model.SkinInfoData;
import com.bytedance.android.shopping.api.mall.multitab.EzMallMultiTab;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.image.ImageInfo;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.ab.ECHybridHostAB;
import com.ss.android.ugc.aweme.commerce.service.models.MallSkinInfoConfig;
import com.ss.android.ugc.aweme.commerce.service.models.MallTabIconConfig;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MultiTabThemePresenter extends QFragmentPresenter implements InterfaceC584600Mpb {
    public C592500N5p a;
    public SimpleDraweeView b;
    public SkinInfoData c;
    public boolean d;
    public final Lazy e;
    public final C0N5Y f;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        C0NIQ c0niq = C0NIQ.LIZ;
        C2430581 c2430581 = new C2430581(this);
        c0niq.getClass();
        C0NIQ.LJ(c2430581);
    }

    @Override // X.InterfaceC584600Mpb
    public final String vK() {
        SkinConfig config;
        C592500N5p c592500N5p = this.a;
        if (c592500N5p == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c592500N5p = null;
        }
        SkinInfoData value = c592500N5p.y.getValue();
        if (value == null || (config = value.getConfig()) == null) {
            return null;
        }
        return ECHybridGsonUtilKt.toJSONString(config);
    }

    /* renamed from: com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.presenter.MultiTabThemePresenter$onBind$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, MultiTabThemePresenter.class, "onThemeChange", "onThemeChange(Z)V", 0);
        }

        public final void invoke(boolean z) {
            ((MultiTabThemePresenter) this.receiver).LLJL(z);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.presenter.MultiTabThemePresenter$onUnBind$1, reason: invalid class name and case insensitive filesystem */
    public /* synthetic */ class C2430581 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
        public C2430581(Object obj) {
            super(1, obj, MultiTabThemePresenter.class, "onThemeChange", "onThemeChange(Z)V", 0);
        }

        public final void invoke(boolean z) {
            ((MultiTabThemePresenter) this.receiver).LLJL(z);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0N5Y] */
    public MultiTabThemePresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.d = C594480NDf.LIZLLL();
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(552));
        this.f = new BaseControllerListener<ImageInfo>() { // from class: X.0N5Y
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                SimpleDraweeView simpleDraweeView;
                ImageInfo imageInfo = (ImageInfo) obj;
                if (imageInfo != null && imageInfo.getHeight() > 0 && (simpleDraweeView = this.LIZ.b) != null) {
                    simpleDraweeView.setAspectRatio(imageInfo.getWidth() / imageInfo.getHeight());
                }
            }
        };
    }

    public final void LLJL(boolean z) {
        if (z != this.d) {
            this.d = z;
            C592500N5p c592500N5p = this.a;
            SkinConfig config = null;
            if (c592500N5p == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c592500N5p = null;
            }
            Map<String, String> map = c592500N5p.i;
            C0NIQ c0niq = C0NIQ.LIZ;
            boolean zLIZLLL = C594480NDf.LIZLLL();
            c0niq.getClass();
            map.put("app_theme", C0NIQ.LJFF(zLIZLLL));
            C592500N5p c592500N5p2 = this.a;
            if (c592500N5p2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c592500N5p2 = null;
            }
            Map<String, String> map2 = c592500N5p2.j;
            boolean zLIZLLL2 = C594480NDf.LIZLLL();
            c0niq.getClass();
            map2.put("app_theme", C0NIQ.LJFF(zLIZLLL2));
            C592500N5p c592500N5p3 = this.a;
            if (c592500N5p3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c592500N5p3 = null;
            }
            c592500N5p3.u.postValue(Boolean.TRUE);
            SkinInfoData skinInfoData = this.c;
            if (skinInfoData != null) {
                config = skinInfoData.getConfig();
            }
            LLJLIL(config);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x008d A[PHI: r0 r2
      0x008d: PHI (r0v10 java.lang.String) = (r0v4 java.lang.String), (r0v14 java.lang.String) binds: [B:44:0x008a, B:30:0x0064] A[DONT_GENERATE, DONT_INLINE]
      0x008d: PHI (r2v6 java.lang.String) = (r2v2 java.lang.String), (r2v8 java.lang.String) binds: [B:44:0x008a, B:30:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJLIL(com.bytedance.android.shopping.api.mall.model.SkinConfig r8) {
        /*
            r7 = this;
            com.facebook.drawee.view.SimpleDraweeView r6 = r7.b
            if (r6 != 0) goto L5
            return
        L5:
            r2 = 0
            if (r8 != 0) goto L36
            androidx.fragment.app.Fragment r0 = r7.getFragment()
            android.view.View r1 = r0.getView()
            if (r1 == 0) goto L1b
            java.lang.String r0 = "#F5F6F9"
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
            r1.setBackgroundColor(r0)
        L1b:
            boolean r0 = X.C594480NDf.LIZLLL()
            if (r0 == 0) goto L30
            r6.setVisibility(r2)
            kotlin.Lazy r0 = r7.e
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            r7.LLJJL(r6, r0)
            return
        L30:
            r0 = 8
            r6.setVisibility(r0)
            return
        L36:
            r6.setVisibility(r2)
            boolean r0 = X.C594480NDf.LIZLLL()
            java.lang.String r5 = ""
            if (r0 == 0) goto L67
            com.bytedance.android.shopping.api.mall.model.SkinConfigStyle r0 = r8.getDark()
            if (r0 == 0) goto L53
            com.bytedance.android.shopping.api.mall.model.SkinConfigPage r0 = r0.getPageStyle()
            if (r0 == 0) goto L53
            java.lang.String r2 = r0.getBgColor()
            if (r2 != 0) goto L54
        L53:
            r2 = r5
        L54:
            com.bytedance.android.shopping.api.mall.model.SkinConfigStyle r0 = r8.getDark()
            if (r0 == 0) goto L8e
            com.bytedance.android.shopping.api.mall.model.SkinConfigPage r0 = r0.getPageStyle()
            if (r0 == 0) goto L8e
            java.lang.String r0 = r0.getBgUrl()
            if (r0 != 0) goto L8d
            goto L8e
        L67:
            com.bytedance.android.shopping.api.mall.model.SkinConfigStyle r0 = r8.getLight()
            if (r0 == 0) goto L79
            com.bytedance.android.shopping.api.mall.model.SkinConfigPage r0 = r0.getPageStyle()
            if (r0 == 0) goto L79
            java.lang.String r2 = r0.getBgColor()
            if (r2 != 0) goto L7a
        L79:
            r2 = r5
        L7a:
            com.bytedance.android.shopping.api.mall.model.SkinConfigStyle r0 = r8.getLight()
            if (r0 == 0) goto L8e
            com.bytedance.android.shopping.api.mall.model.SkinConfigPage r0 = r0.getPageStyle()
            if (r0 == 0) goto L8e
            java.lang.String r0 = r0.getBgUrl()
            if (r0 != 0) goto L8d
            goto L8e
        L8d:
            r5 = r0
        L8e:
            androidx.fragment.app.Fragment r0 = r7.getFragment()     // Catch: java.lang.Exception -> La0
            android.view.View r1 = r0.getView()     // Catch: java.lang.Exception -> La0
            if (r1 == 0) goto Lb1
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r2)     // Catch: java.lang.Exception -> La0
            r1.setBackgroundColor(r0)     // Catch: java.lang.Exception -> La0
            goto Lb1
        La0:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.com2.sd.ma.mul.pre.mul130"
            java.lang.String r2 = "seba"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r0 = "MultiTabThemePresenter handle page background error."
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r4, r0)
        Lb1:
            r7.LLJJL(r6, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.presenter.MultiTabThemePresenter.LLJLIL(com.bytedance.android.shopping.api.mall.model.SkinConfig):void");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        String configHashVal;
        String configHashVal2;
        String configHashVal3;
        this.a = (C592500N5p) getQContext().vmOfFragment(C592500N5p.class);
        EzMallMultiTab.INSTANCE.getClass();
        EzMallMultiTab.LIZ(InterfaceC584600Mpb.class, this);
        C0NIQ c0niq = C0NIQ.LIZ;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this);
        c0niq.getClass();
        C0NIQ.LIZ(anonymousClass1);
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) getQuery().find(R.id.wzu).viewNullable();
        if (simpleDraweeView == null) {
            return;
        }
        this.b = simpleDraweeView;
        C592500N5p c592500N5p = null;
        LLJLIL(null);
        C592500N5p c592500N5p2 = this.a;
        if (c592500N5p2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c592500N5p2 = null;
        }
        c592500N5p2.y.observe(getFragment(), new AObjectS152S0100000_14(this, 365));
        C592500N5p c592500N5p3 = this.a;
        if (c592500N5p3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c592500N5p3 = null;
        }
        String strAl1 = c592500N5p3.al1();
        C0NHX c0nhx = C0NHX.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("skinInfoCacheData.");
        sb.append(strAl1);
        String string = c0nhx.getString(StringBuilderCache.release(sb), "");
        if (string.length() > 0) {
            try {
                SkinInfoData skinInfoData = (SkinInfoData) new Gson().fromJson(string, SkinInfoData.class);
                if (skinInfoData != null && (configHashVal = skinInfoData.getConfigHashVal()) != null && configHashVal.length() != 0) {
                    if (skinInfoData != null) {
                        configHashVal2 = skinInfoData.getConfigHashVal();
                    } else {
                        configHashVal2 = null;
                    }
                    C592500N5p c592500N5p4 = this.a;
                    if (c592500N5p4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        c592500N5p4 = null;
                    }
                    SkinInfoData value = c592500N5p4.y.getValue();
                    if (value != null) {
                        configHashVal3 = value.getConfigHashVal();
                    } else {
                        configHashVal3 = null;
                    }
                    if (!Intrinsics.areEqual(configHashVal2, configHashVal3)) {
                        C592500N5p c592500N5p5 = this.a;
                        if (c592500N5p5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        } else {
                            c592500N5p = c592500N5p5;
                        }
                        c592500N5p.y.setValue(skinInfoData);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.mul.ut.mal56", "gskica", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "getSkinCache error, " + e.getMessage());
            }
        }
    }

    @Override // X.InterfaceC584600Mpb
    public final HashMap<String, Object> ra(String tabId) {
        Object obj;
        Map<? extends String, ? extends Object> map;
        SkinConfig config;
        SkinConfigStyle light;
        Map<String, Object> subTabStyle;
        Object obj2;
        MallSkinInfoConfig mallDefaultDarkDataConfig;
        Map<String, Object> skinInfo;
        Map<? extends String, ? extends Object> map2;
        SkinConfig config2;
        SkinConfigStyle dark;
        Map<String, Object> subTabStyle2;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (C594480NDf.LIZLLL()) {
            C592500N5p c592500N5p = this.a;
            if (c592500N5p == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c592500N5p = null;
            }
            SkinInfoData value = c592500N5p.y.getValue();
            if (value == null || (config2 = value.getConfig()) == null || (dark = config2.getDark()) == null || (subTabStyle2 = dark.getSubTabStyle()) == null || (obj2 = subTabStyle2.get(tabId)) == null) {
                MallTabIconConfig mallTabIconConfig = C616680O0p.LIZ;
                if (mallTabIconConfig != null && (mallDefaultDarkDataConfig = mallTabIconConfig.getMallDefaultDarkDataConfig()) != null && (skinInfo = mallDefaultDarkDataConfig.getSkinInfo()) != null) {
                    obj2 = skinInfo.get(tabId);
                } else {
                    obj2 = null;
                }
            }
            if ((obj2 instanceof Map) && (map2 = (Map) obj2) != null) {
                HashMap<String, Object> map3 = new HashMap<>();
                map3.putAll(map2);
                return map3;
            }
        } else {
            C592500N5p c592500N5p2 = this.a;
            if (c592500N5p2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c592500N5p2 = null;
            }
            SkinInfoData value2 = c592500N5p2.y.getValue();
            if (value2 != null && (config = value2.getConfig()) != null && (light = config.getLight()) != null && (subTabStyle = light.getSubTabStyle()) != null) {
                obj = subTabStyle.get(tabId);
            } else {
                obj = null;
            }
            if ((obj instanceof Map) && (map = (Map) obj) != null) {
                HashMap<String, Object> map4 = new HashMap<>();
                map4.putAll(map);
                return map4;
            }
        }
        return null;
    }

    public final void LLJJL(SimpleDraweeView simpleDraweeView, String str) {
        String str2;
        String str3;
        C0N61 c0n61 = C0N61.LIZIZ;
        C0N5Y c0n5y = this.f;
        HashMap<String, Object> map = new HashMap<>();
        C584300Mp7 c584300Mp7LJIIJJI = ECHybridHostAB.LIZ.LJIIJJI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        boolean z = c584300Mp7LJIIJJI.LIZ;
        String str4 = ProfileManager.VERSION;
        if (!z) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        if (!c584300Mp7LJIIJJI.LIZIZ) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        sb2.append(str3);
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease2);
        sb3.append(c584300Mp7LJIIJJI.LIZ());
        String strRelease3 = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strRelease3);
        if (!c584300Mp7LJIIJJI.LJ) {
            str4 = "0";
        }
        sb4.append(str4);
        map.put("ec_na_mall_preload_image_opt", StringBuilderCache.release(sb4));
        if (!c0n61.LIZLLL(simpleDraweeView, c0n5y, str, "ec_na_mall", "mall_multi_tab_background", map, null, null)) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(str);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(this.f);
            simpleDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        }
    }
}
