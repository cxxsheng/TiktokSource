package com.ss.android.ugc.aweme.discover.utils;

import X.C0ZDV;
import X.C1175940gb7;
import X.C2235411CUm;
import X.C23573095k;
import android.R;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.model.ActivityTag;
import com.ss.android.ugc.aweme.discover.model.TagConfig;
import com.ss.android.ugc.aweme.discover.model.TagTextConf;
import com.ss.android.ugc.aweme.discover.viewmodel.SearchTagMobViewModel;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class ActivityTagShowHelper {
    public final TransmitHandler LIZ;
    public final Keva LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public final HashMap<String, Boolean> LJ;
    public SearchTagMobViewModel LJFF;

    public ActivityTagShowHelper() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ActivityTagShowHelper_<init>_handler");
        this.LIZ = transmitHandler;
        this.LIZIZ = Keva.getRepo("search_tab_activity_tag");
        this.LJ = new HashMap<>();
    }

    public static boolean LIZ(DmtTabLayout.Tab tab) {
        C2235411CUm c2235411CUm;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (tab != null && (c2235411CUm = tab.LJII) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2235411CUm, R.id.icon);
            C2235411CUm c2235411CUm2 = tab.LJII;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
            if (c2235411CUm2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2235411CUm2, com.ss.android.ugc.aweme.R.id.zzo);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getVisibility() == 0) {
                return true;
            }
            C2235411CUm c2235411CUm3 = tab.LJII;
            if (c2235411CUm3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2235411CUm3, R.id.text1);
            }
            AFLambdaS384S0000000_26 aFLambdaS384S0000000_26 = AFLambdaS384S0000000_26.get$arr$(35);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0 || Intrinsics.areEqual(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getTag(), aFLambdaS384S0000000_26.invoke(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3))) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void LIZIZ(DmtTabLayout.Tab tab, boolean z) {
        C2235411CUm c2235411CUm;
        TextView textView;
        CharSequence text;
        if (tab != null && (c2235411CUm = tab.LJII) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2235411CUm, R.id.icon);
            C2235411CUm c2235411CUm2 = tab.LJII;
            if (c2235411CUm2 != null) {
                textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2235411CUm2, com.ss.android.ugc.aweme.R.id.zzo);
            } else {
                textView = null;
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            if (textView != null) {
                textView.setVisibility(8);
                textView.setTag(null);
            }
            if (z) {
                this.LIZIZ.storeBoolean("has_click_tag", true);
                SearchTagMobViewModel searchTagMobViewModel = this.LJFF;
                if (searchTagMobViewModel != null) {
                    String str = this.LIZJ;
                    if (textView != null) {
                        text = textView.getText();
                    } else {
                        text = null;
                    }
                    String strValueOf = String.valueOf(text);
                    String str2 = this.LIZLLL;
                    if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                        Map<String, C1175940gb7> clickTabMap = searchTagMobViewModel.a;
                        Intrinsics.checkNotNullExpressionValue(clickTabMap, "clickTabMap");
                        if (str2 == null) {
                            str2 = "goods";
                        }
                        clickTabMap.put(str, new C1175940gb7(strValueOf, str, str2));
                    }
                }
            }
            QmiHandler.removeCallbacksAndMessages2(this.LIZ, null);
        }
    }

    public final void LIZJ(final DmtTabLayout.Tab tab, ActivityTag activityTag) {
        final TextView textView;
        final TextView textView2;
        final SmartImageView smartImageView;
        String tagShowPriority;
        String tagUrl;
        String tagType;
        long jLongValue;
        int iIntValue;
        Integer maxShowTime;
        String text;
        TagTextConf tagTextConf;
        float fFloatValue;
        String textColor;
        String textBg;
        String text2;
        TagTextConf tagTextConf2;
        TagTextConf tagTextConf3;
        TagTextConf tagTextConf4;
        TagTextConf tagTextConf5;
        Float textSize;
        String tagShowPriority2;
        int i;
        String tagShowPriority3;
        int i2;
        if (tab != null && tab.LJII != null && activityTag.getTagConfig() != null) {
            TagConfig tagConfig = activityTag.getTagConfig();
            Intrinsics.checkNotNull(tagConfig);
            if (tagConfig.getMaxShowTime() != null) {
                final C2235411CUm c2235411CUm = tab.LJII;
                c2235411CUm.setClipChildren(false);
                ViewParent parent = c2235411CUm.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) parent).setClipChildren(false);
                C2235411CUm c2235411CUm2 = tab.LJII;
                Long showEndTime = null;
                if (c2235411CUm2 != null) {
                    textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2235411CUm2, R.id.text1);
                } else {
                    textView = null;
                }
                C2235411CUm c2235411CUm3 = tab.LJII;
                if (c2235411CUm3 != null) {
                    textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2235411CUm3, com.ss.android.ugc.aweme.R.id.zzo);
                } else {
                    textView2 = null;
                }
                C2235411CUm c2235411CUm4 = tab.LJII;
                if (c2235411CUm4 != null) {
                    smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2235411CUm4, R.id.icon);
                } else {
                    smartImageView = null;
                }
                if (textView2 != null) {
                    TagConfig tagConfig2 = activityTag.getTagConfig();
                    if (tagConfig2 != null) {
                        tagShowPriority3 = tagConfig2.getTagShowPriority();
                    } else {
                        tagShowPriority3 = null;
                    }
                    if (Intrinsics.areEqual(tagShowPriority3, "tag_text")) {
                        i2 = 0;
                    } else {
                        i2 = 8;
                    }
                    textView2.setVisibility(i2);
                }
                if (smartImageView != null) {
                    TagConfig tagConfig3 = activityTag.getTagConfig();
                    if (tagConfig3 != null) {
                        tagShowPriority2 = tagConfig3.getTagShowPriority();
                    } else {
                        tagShowPriority2 = null;
                    }
                    if (!Intrinsics.areEqual(tagShowPriority2, "tag_text")) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    smartImageView.setVisibility(i);
                }
                TagConfig tagConfig4 = activityTag.getTagConfig();
                if (tagConfig4 != null) {
                    tagShowPriority = tagConfig4.getTagShowPriority();
                } else {
                    tagShowPriority = null;
                }
                String str = "";
                if (Intrinsics.areEqual(tagShowPriority, "tag_text")) {
                    if (textView2 != null) {
                        ViewExtensionsKt.LJII(textView2);
                    }
                    TagConfig tagConfig5 = activityTag.getTagConfig();
                    if (tagConfig5 != null && (tagTextConf5 = tagConfig5.getTagTextConf()) != null && (textSize = tagTextConf5.getTextSize()) != null) {
                        fFloatValue = textSize.floatValue();
                    } else {
                        fFloatValue = 9.0f;
                    }
                    TagConfig tagConfig6 = activityTag.getTagConfig();
                    if (tagConfig6 == null || (tagTextConf4 = tagConfig6.getTagTextConf()) == null || (textColor = tagTextConf4.getTextColor()) == null) {
                        textColor = "#FFFFFF";
                    }
                    TagConfig tagConfig7 = activityTag.getTagConfig();
                    if (tagConfig7 == null || (tagTextConf3 = tagConfig7.getTagTextConf()) == null || (textBg = tagTextConf3.getTextBg()) == null) {
                        textBg = "#FE2C55";
                    }
                    if (textView2 != null) {
                        try {
                            textView2.setTextSize(1, fFloatValue);
                            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textColor));
                            Integer num = 4;
                            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, num.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            Integer num2 = 1;
                            int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, num2.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            Integer num3 = 4;
                            int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, num3.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            Integer num4 = 1;
                            textView2.setPadding(iRoundToInt, iRoundToInt2, iRoundToInt3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, num4.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            TagConfig tagConfig8 = activityTag.getTagConfig();
                            if (tagConfig8 == null || (tagTextConf2 = tagConfig8.getTagTextConf()) == null || (text2 = tagTextConf2.getText()) == null) {
                                text2 = "";
                            }
                            textView2.setText(text2);
                            GradientDrawable gradientDrawable = new GradientDrawable();
                            gradientDrawable.setShape(0);
                            gradientDrawable.setCornerRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textBg));
                            textView2.setBackground(gradientDrawable);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ut.act48", "stag", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                    final AFLambdaS384S0000000_26 aFLambdaS384S0000000_26 = AFLambdaS384S0000000_26.get$arr$(36);
                    if (textView2 != null) {
                        textView2.setTag(aFLambdaS384S0000000_26.invoke(textView));
                        ViewExtensionsKt.LJII(textView2);
                    }
                    TimonTransmit.android_view_View_post(c2235411CUm, new Runnable() { // from class: com.ss.android.ugc.aweme.discover.utils.ActivityTagShowHelper$reLayoutTextTag$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            TextView textView3 = textView;
                            if (textView3 != null) {
                                final int right = textView3.getRight();
                                final ALambdaS885S0100000_1 aLambdaS885S0100000_1 = new ALambdaS885S0100000_1(textView2, 98);
                                aLambdaS885S0100000_1.invoke(Integer.valueOf(-right));
                                final View view = textView2;
                                if (view != null) {
                                    final Function1<TextView, String> function1 = aFLambdaS384S0000000_26;
                                    final TextView textView4 = textView;
                                    final View view2 = c2235411CUm;
                                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.03aH
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            if (!Intrinsics.areEqual(view.getTag(), function1.invoke(textView4))) {
                                                return;
                                            }
                                            int iRoundToInt4 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                            int width = view2.getWidth() - right;
                                            int iRoundToInt5 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                            view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                                            int width2 = view.getWidth();
                                            if (width2 > width - iRoundToInt4) {
                                                iRoundToInt4 = width - width2;
                                            }
                                            int i3 = iRoundToInt4 - iRoundToInt5;
                                            int i4 = right;
                                            if (i4 <= (-i3)) {
                                                i3 = -i4;
                                            }
                                            aLambdaS885S0100000_1.invoke(Integer.valueOf(i3));
                                            ViewExtensionsKt.LJIIIIZZ(view);
                                        }
                                    });
                                }
                            }
                        }
                    });
                } else {
                    TagConfig tagConfig9 = activityTag.getTagConfig();
                    Intrinsics.checkNotNull(tagConfig9);
                    if (tagConfig9.getIconHeight() > 0) {
                        TagConfig tagConfig10 = activityTag.getTagConfig();
                        Intrinsics.checkNotNull(tagConfig10);
                        int iconWidth = tagConfig10.getIconWidth();
                        TagConfig tagConfig11 = activityTag.getTagConfig();
                        Intrinsics.checkNotNull(tagConfig11);
                        int iconHeight = tagConfig11.getIconHeight();
                        if (smartImageView != null) {
                            ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
                            if (layoutParams != null) {
                                layoutParams.width = C23573095k.LIZLLL(iconWidth);
                            }
                            ViewGroup.LayoutParams layoutParams2 = smartImageView.getLayoutParams();
                            if (layoutParams2 != null) {
                                layoutParams2.height = C23573095k.LIZLLL(iconHeight);
                            }
                        }
                    }
                    String[] strArr = new String[1];
                    TagConfig tagConfig12 = activityTag.getTagConfig();
                    if (tagConfig12 != null) {
                        tagUrl = tagConfig12.getTagUrl();
                    } else {
                        tagUrl = null;
                    }
                    strArr[0] = tagUrl;
                    Lighten.load(new BaseImageUrlModel(CollectionsKt__CollectionsKt.arrayListOf(strArr))).loadBitmap(new ImageLoadListener() { // from class: X.0dHf
                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onCanceled() {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onFailed(Throwable th2) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onProgress(float f) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onCompleted(Bitmap bitmap) {
                            Resources resources;
                            ViewGroup.MarginLayoutParams marginLayoutParams;
                            C1275970jCS.LIZ(bitmap);
                            DmtTabLayout.Tab tab2 = tab;
                            SmartImageView smartImageView2 = smartImageView;
                            ViewGroup.LayoutParams layoutParams3 = null;
                            if (smartImageView2 != null) {
                                resources = smartImageView2.getResources();
                            } else {
                                resources = null;
                            }
                            tab2.LIZIZ = new BitmapDrawable(resources, bitmap);
                            tab2.LIZLLL();
                            SmartImageView smartImageView3 = smartImageView;
                            if (smartImageView3 != null) {
                                layoutParams3 = smartImageView3.getLayoutParams();
                            }
                            if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                                marginLayoutParams.bottomMargin = 0;
                            }
                        }
                    });
                }
                Keva keva = this.LIZIZ;
                keva.storeInt("cur_whow_cnt", keva.getInt("cur_whow_cnt", 0) + 1);
                this.LIZJ = activityTag.getSearchId();
                TagConfig tagConfig13 = activityTag.getTagConfig();
                if (tagConfig13 == null || (tagType = tagConfig13.getTagType()) == null) {
                    tagType = "";
                }
                this.LIZLLL = tagType;
                SearchTagMobViewModel searchTagMobViewModel = this.LJFF;
                if (searchTagMobViewModel != null) {
                    String searchId = activityTag.getSearchId();
                    TagConfig tagConfig14 = activityTag.getTagConfig();
                    if (tagConfig14 != null && (tagTextConf = tagConfig14.getTagTextConf()) != null) {
                        text = tagTextConf.getText();
                    } else {
                        text = null;
                    }
                    String str2 = this.LIZLLL;
                    if (str2 != null) {
                        str = str2;
                    }
                    if (searchId != null && !StringsKt__StringsKt.isBlank(searchId)) {
                        C1175940gb7 c1175940gb7 = new C1175940gb7(text, searchId, str);
                        C0ZDV c0zdv = searchTagMobViewModel.b.get(searchId);
                        if (c0zdv == null) {
                            Map<String, C1175940gb7> showTabMap = searchTagMobViewModel.c;
                            Intrinsics.checkNotNullExpressionValue(showTabMap, "showTabMap");
                            showTabMap.put(searchId, c1175940gb7);
                        } else {
                            searchTagMobViewModel.b.remove(searchId);
                            SearchTagMobViewModel.Yk1(c0zdv, c1175940gb7);
                        }
                    }
                }
                this.LIZIZ.storeLong("last_show_time", System.currentTimeMillis());
                TagConfig tagConfig15 = activityTag.getTagConfig();
                if (tagConfig15 != null) {
                    showEndTime = tagConfig15.getShowEndTime();
                }
                if (showEndTime == null) {
                    jLongValue = Long.MAX_VALUE;
                } else {
                    jLongValue = showEndTime.longValue() * 1000;
                }
                long extraNow = jLongValue - activityTag.getExtraNow();
                TagConfig tagConfig16 = activityTag.getTagConfig();
                if (tagConfig16 != null && (maxShowTime = tagConfig16.getMaxShowTime()) != null) {
                    iIntValue = maxShowTime.intValue();
                } else {
                    iIntValue = 0;
                }
                long jCoerceAtMost = RangesKt___RangesKt.coerceAtMost(extraNow, iIntValue * 1000);
                if (jCoerceAtMost <= 0) {
                    LIZIZ(tab, false);
                } else {
                    this.LIZ.postDelayed(new Runnable() { // from class: X.0gbD
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LIZIZ(tab, false);
                        }
                    }, jCoerceAtMost);
                }
            }
        }
    }
}
