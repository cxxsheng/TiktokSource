package com.ss.android.ugc.aweme.lvideo.theater.newui.presenter;

import X.C09HY;
import X.C09IS;
import X.C09IT;
import X.C09LB;
import X.C0ULD;
import X.C1311804y1;
import X.C408970Fu0;
import X.C815870Vsk;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS32S0200000_19;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.dux.infopanel.DuxInfoPanelView;
import com.bytedance.dux.infopanel.action.DuxInfoPanelSingleBtnActionView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.core.listener.BitmapSupplier;
import com.bytedance.lighten.core.listener.IBitmapFactory;
import com.bytedance.lighten.core.listener.ITransform;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.button.MaterialButton;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.lvt_entry_guide.GuideActionType;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.lvt_entry_guide.GuideContentType;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes13.dex */
public final class NewContentAvailableGuidePresenter extends QFragmentPresenter {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public C815870Vsk d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewContentAvailableGuidePresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(fragment, 541));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(fragment, 527));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(fragment, 528));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJJL(java.lang.String r8) {
        /*
            r7 = this;
            kotlin.Lazy r0 = r7.a
            java.lang.Object r0 = r0.getValue()
            X.09LB r0 = (X.C09LB) r0
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.Boolean> r1 = r0.c
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.setValue(r0)
            X.0Vsk r0 = r7.d
            if (r0 == 0) goto L60
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "lvideo_page"
            r2.appendParam(r1, r0)
            java.lang.String r1 = "button_name"
            java.lang.String r0 = "red_dot_popup"
            r2.appendParam(r1, r0)
            X.0Vsk r0 = r7.d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.ugc.aweme.lvideo.theater.api.model.lvt_entry_guide.GuideActionType r0 = r0.LIZ()
            if (r0 == 0) goto L67
            int[] r1 = X.C0ULD.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L64
            r0 = 2
            if (r1 == r0) goto L61
            r0 = 3
            if (r1 != r0) goto L67
            java.lang.String r1 = "favorite_popup"
        L43:
            java.lang.String r0 = "button_type"
            r2.appendParam(r0, r1)
            java.lang.String r0 = "section"
            r2.appendParam(r0, r8)
            java.lang.String r0 = "lv_button_click"
            java.util.Map r1 = r2.builder()
            java.lang.String r2 = "com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.NewContentAvailableGuidePresenter"
            java.lang.String r3 = "com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.NewContentAvailableGuidePresenter"
            java.lang.String r4 = "reportGuideClose"
            java.lang.String r5 = "(Ljava/lang/String;)V"
            java.lang.String r6 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r0, r1, r2, r3, r4, r5, r6)
        L60:
            return
        L61:
            java.lang.String r1 = "purchase_popup"
            goto L43
        L64:
            java.lang.String r1 = "appointed_popup"
            goto L43
        L67:
            java.lang.String r1 = ""
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.NewContentAvailableGuidePresenter.LLJJL(java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        ((C09HY) this.b.getValue()).h.observe(getQContext().lifecycleOwner(), new C1311804y1(new ALambdaS934S0100000_50(this, 168)));
        ((C09HY) this.c.getValue()).h.observe(getQContext().lifecycleOwner(), new C1311804y1(new ALambdaS934S0100000_50(this, 169)));
    }

    /* JADX WARN: Type inference failed for: r2v9, types: [T, androidx.fragment.app.DialogFragment, com.bytedance.dux.panel.DuxBasicPanel] */
    public final void LLJL(Fragment fragment) {
        List<String> listLIZ;
        int i;
        String str;
        if (fragment != null && fragment.isAdded() && this.d != null) {
            FragmentManager childFragmentManager = fragment.getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            Context context = fragment.getContext();
            if (context == null) {
                return;
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(context, new ACListenerS16S0200000_2(this, objectRef, 776), null, false, false, 28, null);
            basicPanelDefaultHeader.LJII.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f0844b4));
            ViewExtensionsKt.expandTouchArea(basicPanelDefaultHeader.LJII, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
            DuxInfoPanelView duxInfoPanelView = new DuxInfoPanelView(context, 0);
            DuxInfoPanelSingleBtnActionView duxInfoPanelSingleBtnActionView = new DuxInfoPanelSingleBtnActionView(context, DuxInfoPanelSingleBtnActionView.Style.PRIMARY);
            duxInfoPanelSingleBtnActionView.setBtnOnClickListener(new ACListenerS32S0200000_19(this, objectRef, 34));
            duxInfoPanelSingleBtnActionView.setBtnText("去看看");
            C815870Vsk c815870Vsk = this.d;
            Intrinsics.checkNotNull(c815870Vsk);
            if (c815870Vsk.LJ() == GuideContentType.LIVE) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(duxInfoPanelSingleBtnActionView, R.id.cl__res_0x7f0a157d);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                ((MaterialButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setIcon(ContextCompat.getDrawable(context, R.drawable.__res_0x7f0844b1));
            }
            duxInfoPanelView.setBottomActionView(duxInfoPanelSingleBtnActionView, true);
            ViewGroup.LayoutParams layoutParams = duxInfoPanelSingleBtnActionView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxInfoPanelSingleBtnActionView, marginLayoutParams);
            ImageView topBannerView = duxInfoPanelView.getTopBannerView();
            ViewGroup.LayoutParams layoutParams2 = topBannerView.getLayoutParams();
            if (layoutParams2 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams2.width = -1;
                marginLayoutParams2.height = DuxUnitExtensionKt.LIZJ(context) / 2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(topBannerView, marginLayoutParams2);
                C815870Vsk c815870Vsk2 = this.d;
                Intrinsics.checkNotNull(c815870Vsk2);
                C408970Fu0 c408970Fu0LJFF = c815870Vsk2.LJFF();
                if (c408970Fu0LJFF != null) {
                    listLIZ = c408970Fu0LJFF.LIZ();
                } else {
                    listLIZ = null;
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(listLIZ));
                DisplayMetrics displayMetrics = C09IS.LIZ;
                lightenImageRequestBuilderLoad.LIZLLL(C09IT.LIZIZ(topBannerView));
                lightenImageRequestBuilderLoad.transform(new ITransform() { // from class: X.0L0S
                    @Override // com.bytedance.lighten.core.listener.ITransform
                    public final String getKey() {
                        return "cut_height_transform";
                    }

                    @Override // com.bytedance.lighten.core.listener.ITransform
                    public final BitmapSupplier transform(Bitmap srcBitmap, IBitmapFactory factory) {
                        Intrinsics.checkNotNullParameter(srcBitmap, "srcBitmap");
                        Intrinsics.checkNotNullParameter(factory, "factory");
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(srcBitmap, 0, 0, srcBitmap.getWidth(), srcBitmap.getHeight() - 50);
                        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                        BitmapSupplier bitmapSupplierCreateBitmap = factory.createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                        Intrinsics.checkNotNullExpressionValue(bitmapSupplierCreateBitmap, "createBitmap(...)");
                        return bitmapSupplierCreateBitmap;
                    }
                });
                lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f0844a9);
                lightenImageRequestBuilderLoad.LJIJI = R.drawable.__res_0x7f0844a9;
                lightenImageRequestBuilderLoad.intoImageView(topBannerView);
                lightenImageRequestBuilderLoad.display();
                StringBuilder sb = StringBuilderCache.get();
                sb.append((char) 12298);
                C815870Vsk c815870Vsk3 = this.d;
                Intrinsics.checkNotNull(c815870Vsk3);
                sb.append(c815870Vsk3.LIZLLL());
                sb.append((char) 12299);
                String strRelease = StringBuilderCache.release(sb);
                if (strRelease.length() > 24) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    String strSubstring = strRelease.substring(0, 21);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    sb2.append(strSubstring);
                    sb2.append("...");
                    strRelease = StringBuilderCache.release(sb2);
                }
                StringBuilder sb3 = new StringBuilder();
                C815870Vsk c815870Vsk4 = this.d;
                Intrinsics.checkNotNull(c815870Vsk4);
                GuideActionType guideActionTypeLIZ = c815870Vsk4.LIZ();
                if (guideActionTypeLIZ == null) {
                    i = -1;
                } else {
                    i = C0ULD.LIZ[guideActionTypeLIZ.ordinal()];
                }
                String str2 = "";
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            str = "";
                        } else {
                            str = "你收藏的";
                        }
                    } else {
                        str = "你购买的";
                    }
                } else {
                    str = "你预约的";
                }
                sb3.append(str);
                sb3.append(strRelease);
                C815870Vsk c815870Vsk5 = this.d;
                Intrinsics.checkNotNull(c815870Vsk5);
                sb3.append(String.valueOf(c815870Vsk5.LJIIIIZZ()));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(duxInfoPanelView, R.id.tv_title);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                AppCompatTextView appCompatTextView = (AppCompatTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                appCompatTextView.setGravity(1);
                appCompatTextView.setText(sb3.toString());
                appCompatTextView.setTypeface(null, 0);
                duxInfoPanelView.setDesc(null);
                builder.content(duxInfoPanelView);
                builder.header(basicPanelDefaultHeader);
                builder.allowHeaderFloating(true);
                ?? Build = builder.build();
                objectRef.element = Build;
                Build.show(childFragmentManager, "NewContentAvailableGuide");
                ((C09LB) this.a.getValue()).c.setValue(Boolean.TRUE);
                if (this.d != null) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "lvideo_page");
                    eventMapBuilderNewBuilder.appendParam("button_name", "red_dot_popup");
                    C815870Vsk c815870Vsk6 = this.d;
                    Intrinsics.checkNotNull(c815870Vsk6);
                    GuideActionType guideActionTypeLIZ2 = c815870Vsk6.LIZ();
                    if (guideActionTypeLIZ2 != null) {
                        int i2 = C0ULD.LIZ[guideActionTypeLIZ2.ordinal()];
                        if (i2 != 1) {
                            if (i2 != 2) {
                                if (i2 == 3) {
                                    str2 = "favorite_popup";
                                }
                            } else {
                                str2 = "purchase_popup";
                            }
                        } else {
                            str2 = "appointed_popup";
                        }
                    }
                    eventMapBuilderNewBuilder.appendParam("button_type", str2);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("lv_button_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.NewContentAvailableGuidePresenter", "com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.NewContentAvailableGuidePresenter", "reportGuideShow", "()V", "0");
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
    }
}
