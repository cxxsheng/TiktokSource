package com.ss.android.ugc.aweme.profile.panda.bubble;

import X.C098S;
import X.C1005390cA2;
import X.C1044620dBJ;
import X.C10PI;
import X.C10TV;
import X.C10TZ;
import X.C19274310Ly;
import X.C19282610Pd;
import X.C2226908hE;
import X.C2401111IsM;
import X.C305430BrO;
import X.C415230G9u;
import X.C984150bbm;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.PopoverHelper;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.nearby.ImpressionData;
import com.ss.android.ugc.aweme.profile.api.CollectionType;
import com.ss.android.ugc.aweme.profile.dot.collect.CollectDotKevaManager;
import com.ss.android.ugc.aweme.profile.panda.PandaTabLayout;
import com.ss.android.ugc.aweme.profile.tab2.collect_tab.CollectDotDataCenter;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS182S0101000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class CollectBubbleDotManager {
    public final C10TZ LIZ;

    public CollectBubbleDotManager(C10TZ pandaZoo) {
        Intrinsics.checkNotNullParameter(pandaZoo, "pandaZoo");
        this.LIZ = pandaZoo;
    }

    public static void LIZ(int i, String bubbleTxt) {
        C19282610Pd c19282610Pd;
        Intrinsics.checkNotNullParameter(bubbleTxt, "bubbleTxt");
        if (i == CollectionType.PoiCollectionType.getClientType() || i == CollectionType.GrouponCollectionType.getClientType()) {
            JSONObject jSONObject = (JSONObject) CollectDotDataCenter.LIZ(i);
            Object objOpt = null;
            if (jSONObject != null) {
                objOpt = jSONObject.opt("bubble");
            }
            if ((objOpt instanceof C19282610Pd) && (c19282610Pd = (C19282610Pd) objOpt) != null) {
                String str = "";
                C2401111IsM.LIZIZ.LLLLII(C984150bbm.LIZ(new ImpressionData(ImpressionData.Type.EXPOSE, "nearby#bubble#profile#collect#profile", "", c19282610Pd.LJIIJJI()), 7));
                if (StringExtKt.isNotNullOrEmpty(c19282610Pd.LJI()) && !C1005390cA2.LIZ) {
                    Long lLJFF = c19282610Pd.LJFF();
                    String strLJI = c19282610Pd.LJI();
                    if (strLJI != null) {
                        str = strLJI;
                    }
                    C1005390cA2.LIZIZ(lLJFF, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("item_list", str)));
                }
            }
        }
    }

    public final void LIZIZ(View view, String bubbleTxt, int i, C2226908hE c2226908hE) {
        FragmentActivity fragmentActivityLJFF;
        Boolean boolValueOf;
        Activity activity;
        int measuredWidth;
        DuxPopover duxPopover;
        Intrinsics.checkNotNullParameter(bubbleTxt, "bubbleTxt");
        if (view == null || (fragmentActivityLJFF = this.LIZ.LJFF()) == null || C19274310Ly.LIZ()) {
            return;
        }
        if (this.LIZ.LJIL()) {
            C415230G9u.LIZ("开始尝试展示一级收藏tab气泡红点失败，因为当前选中了收藏tab");
            if (i == CollectionType.PoiCollectionType.getClientType() || i == CollectionType.GrouponCollectionType.getClientType()) {
                C10TZ c10tz = this.LIZ;
                c10tz.getClass();
                C10TV c10tvLIZLLL = c10tz.LIZLLL(PandaTabLayout.class);
                if (c10tvLIZLLL != null) {
                    c10tvLIZLLL.LJJIL().LIZLLL.LIZ = i;
                    return;
                }
                return;
            }
            return;
        }
        if (C098S.LIZIZ(Boolean.valueOf(this.LIZ.q.LIZIZ))) {
            C415230G9u.LIZ(" 个人页有气泡正在展示，就不展示气泡了, 直接降级了");
            if (!this.LIZ.LJIL()) {
                this.LIZ.LJJIJIIJIL();
                LIZ(i, bubbleTxt);
                return;
            }
            return;
        }
        C10PI.LIZ.getClass();
        DuxPopover duxPopover2 = C10PI.LIZIZ;
        SmartImageView smartImageView = null;
        if (duxPopover2 != null) {
            boolValueOf = Boolean.valueOf(duxPopover2.isShowing());
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf)) {
            C415230G9u.LIZ("收藏气泡正在展示，不再重复调用");
            return;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        int i2 = iArr[1];
        int iLIZIZ = C305430BrO.LIZIZ(fragmentActivityLJFF) - HomepageCommonService.LJII().LIZIZ();
        if (i2 >= 0 && i2 <= iLIZIZ) {
            this.LIZ.q.LIZIZ = true;
            CollectDotKevaManager.LJ(i);
            C415230G9u.LIZ("成功展示一级收藏tab气泡红点");
            this.LIZ.LJIILIIL().LIZLLL.LIZLLL = true;
            final ALambdaS869S0100000_38 aLambdaS869S0100000_38 = new ALambdaS869S0100000_38(this, 568);
            final ALambdaS182S0101000_38 aLambdaS182S0101000_38 = new ALambdaS182S0101000_38(this, i, 0);
            DuxPopover duxPopover3 = C10PI.LIZIZ;
            if (duxPopover3 == null || !duxPopover3.isShowing()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("开始准备弹出气泡 ");
                sb.append(view.getContext() instanceof Activity);
                C415230G9u.LIZ(StringBuilderCache.release(sb));
                Context context = view.getContext();
                if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                    if (c2226908hE != null) {
                        smartImageView = new SmartImageView(activity);
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hE);
                        lightenImageRequestBuilderLoad.placeholder(R.color.BGInput);
                        lightenImageRequestBuilderLoad.into(smartImageView);
                        lightenImageRequestBuilderLoad.display(new ImageDisplayListener() { // from class: X.0csW
                            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                            public final void onComplete(Uri uri, View view2, ImageInfo imageInfo, Animatable animatable) {
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                            public final void onIntermediateImageFailed(Uri uri, Throwable th) {
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                            public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                            public final void onRelease(Uri uri) {
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                            public final void onStart(Uri uri, View view2) {
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                            public final void onFailed(Uri uri, View view2, Throwable th) {
                                if (view2 != null) {
                                    view2.setVisibility(8);
                                }
                            }
                        });
                    }
                    LinearLayout linearLayout = new LinearLayout(activity);
                    linearLayout.setOrientation(0);
                    linearLayout.setGravity(16);
                    linearLayout.setBackground(ResUtilKt.getDrawable(R.drawable.__res_0x7f08515b));
                    if (smartImageView != null) {
                        linearLayout.addView(smartImageView);
                        float f = 24;
                        C1044620dBJ.LJJJZ(smartImageView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        C1044620dBJ.LJJJLL(smartImageView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        ViewExtensionFunctionsKt.setMargin(smartImageView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
                    }
                    TextView textView = new TextView(linearLayout.getContext());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.LayoutParams(-2, -2));
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6FFFFFF"));
                    if (smartImageView == null) {
                        float f2 = 12;
                        textView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    } else {
                        float f3 = 12;
                        textView.setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                    textView.setText(bubbleTxt);
                    textView.setTextSize(13.0f);
                    textView.setTextColor(ResUtilKt.getColor(R.color.ConstTextInverse));
                    linearLayout.addView(textView);
                    DuxPopover.Builder builder = new DuxPopover.Builder(activity);
                    builder.setUseDefaultView(false);
                    builder.setView(linearLayout);
                    builder.setNeedArrow(true);
                    builder.setBubbleText(bubbleTxt);
                    builder.setXOffset(0);
                    builder.setYOffset(0);
                    builder.setArrowOffset(0.0f);
                    builder.showAsDropDown(true);
                    builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#393B44"));
                    builder.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.10P6
                        @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
                        public final void bubbleDismiss() {
                            C415230G9u.LIZ("气泡：dismiss");
                            C10PI.LIZ.getClass();
                            C10PI.LIZIZ = null;
                            aLambdaS869S0100000_38.invoke();
                        }
                    });
                    builder.setOnClickListener(new DuxPopover.OnBubbleClickListener() { // from class: X.10P7
                        @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleClickListener
                        public final void clickBubble() {
                            aLambdaS182S0101000_38.invoke();
                        }
                    });
                    C10PI.LIZIZ = builder.build();
                    int[] iArr2 = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr2);
                    DuxPopover duxPopover4 = C10PI.LIZIZ;
                    if (duxPopover4 != null) {
                        measuredWidth = duxPopover4.getMeasuredWidth();
                    } else {
                        measuredWidth = 0;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("anchorPos=[");
                    sb2.append(iArr2[0]);
                    sb2.append(',');
                    sb2.append(iArr2[1]);
                    sb2.append("]width=");
                    sb2.append(view.getWidth());
                    sb2.append(" height=");
                    sb2.append(view.getHeight());
                    C415230G9u.LIZ(StringBuilderCache.release(sb2));
                    float f4 = measuredWidth / 2;
                    if (!TextUtils.isEmpty(bubbleTxt) && (duxPopover = C10PI.LIZIZ) != null) {
                        PopoverHelper.LIZ.showPopoverSmartly(duxPopover, view, 80, true, f4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 25, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + (-((int) f4)), 0, false);
                        C415230G9u.LIZ("气泡：showPopoverSmartly");
                    }
                }
            }
            LIZ(i, bubbleTxt);
            return;
        }
        C415230G9u.LIZ("气泡anchor不在用户可见范围内。直接走降级策略");
        if (!this.LIZ.LJIL()) {
            this.LIZ.LJJIJIIJIL();
            LIZ(i, bubbleTxt);
        }
    }
}
