package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.livenotice.ui;

import X.C0M4T;
import X.C0M4U;
import X.C0XNL;
import X.C225800nF;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.sticker.LiveStickerClickAreaExperiment;
import com.ss.android.ugc.aweme.feed.sticker.LiveStickerUIExperiment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import java.util.GregorianCalendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes6.dex */
public class LiveNoticeStickerCoreView extends FrameLayout {
    public Map<Integer, View> a;
    public long b;
    public int c;

    public final int getCurIsHavingProduct() {
        return this.c;
    }

    public final long getCurSelectTime() {
        return this.b;
    }

    public int getLayoutId() {
        if (!LiveStickerUIExperiment.LIZJ()) {
            return R.layout.__res_0x7f0d0280;
        }
        return R.layout.__res_0x7f0d2214;
    }

    public final void setCurIsHavingProduct(int i) {
        this.c = i;
        setEconomyUI(i);
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.int9.ru.st.liv570.ui.LiveNoticeStickerCoreView", "com_ss_android_ugc_gamora_editor_v2_sticker_interact2_runtime_sticker_livenotice_ui_LiveNoticeStickerCoreView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setCurSelectTime(long j) throws Resources.NotFoundException {
        this.b = j;
        ((TextView) LIZ(R.id.c9w)).setText(C0M4U.LIZIZ(Long.valueOf(j)));
        if (!LiveStickerUIExperiment.LIZJ()) {
            TextView textView = (TextView) LIZ(R.id.c9v);
            Long lValueOf = Long.valueOf(j);
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setText(C0M4U.LIZ(lValueOf, context, System.currentTimeMillis()));
            return;
        }
        TextView textView2 = (TextView) LIZ(R.id.c9v);
        Long lValueOf2 = Long.valueOf(j);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strRelease = "";
        if (lValueOf2 != null) {
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            gregorianCalendar.setTimeInMillis(lValueOf2.longValue());
            new GregorianCalendar().setTimeInMillis(jCurrentTimeMillis);
            long jLJ = C0M4T.LJ(jCurrentTimeMillis, lValueOf2.longValue());
            String strLIZIZ = C0M4T.LIZIZ(lValueOf2.longValue(), context2);
            if (jLJ == 0) {
                strLIZIZ = context2.getResources().getString(R.string.__res_0x7f111f5f);
                Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getString(...)");
            } else if (jLJ == 1) {
                strLIZIZ = context2.getResources().getString(R.string.__res_0x7f111f60);
                Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getString(...)");
            } else if (jLJ == 2) {
                strLIZIZ = context2.getResources().getString(R.string.__res_0x7f111f5e);
                Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getString(...)");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(gregorianCalendar.get(2) + 1);
            sb.append((char) 26376);
            sb.append(gregorianCalendar.get(5));
            sb.append((char) 26085);
            String strRelease2 = StringBuilderCache.release(sb);
            if (Intrinsics.areEqual(strLIZIZ, "")) {
                strRelease = strRelease2;
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease2);
                sb2.append(strLIZIZ);
                strRelease = StringBuilderCache.release(sb2);
            }
        }
        textView2.setText(strRelease);
    }

    private final void setEconomyUI(int i) {
        User curUser;
        UrlModel avatarThumb;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        View viewLIZ = LIZ(R.id.c9x);
        if (viewLIZ != null) {
            int i2 = 0;
            int i3 = R.drawable.__res_0x7f082773;
            List<String> urlList = null;
            layoutParams = null;
            ViewGroup.LayoutParams layoutParams3 = null;
            layoutParams = null;
            ViewGroup.LayoutParams layoutParams4 = null;
            urlList = null;
            if (i == 1) {
                View viewLIZ2 = LIZ(R.id.y2w);
                if (viewLIZ2 != null) {
                    viewLIZ2.setVisibility(8);
                }
                if (!LiveStickerUIExperiment.LIZJ()) {
                    if (!LiveStickerUIExperiment.LIZ() && !LiveStickerUIExperiment.LIZIZ()) {
                        TextView textView = (TextView) LIZ(R.id._2_4_res_0x7f0abe0c);
                        if (textView != null) {
                            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06122e));
                        }
                        ImageView imageView = (ImageView) LIZ(R.id.hdi);
                        if (imageView != null) {
                            imageView.setImageResource(R.drawable.__res_0x7f083115);
                        }
                    } else {
                        TextView textView2 = (TextView) LIZ(R.id._2_4_res_0x7f0abe0c);
                        if (textView2 != null) {
                            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06122f));
                        }
                        ImageView imageView2 = (ImageView) LIZ(R.id.hdi);
                        if (imageView2 != null) {
                            imageView2.setImageResource(R.drawable.__res_0x7f082773);
                        }
                    }
                } else if (LiveStickerClickAreaExperiment.LIZ()) {
                    TextView textView3 = (TextView) LIZ(R.id._2_4_res_0x7f0abe0c);
                    if (textView3 != null) {
                        textView3.setTextSize(13.0f);
                    }
                    TextView textView4 = (TextView) LIZ(R.id._2_4_res_0x7f0abe0c);
                    if (textView4 != null) {
                        ViewExtensionFunctionsKt.setBold(textView4, true, true);
                    }
                    View viewLIZ3 = LIZ(R.id.hdi);
                    if (viewLIZ3 != null) {
                        View viewLIZ4 = LIZ(R.id.hdi);
                        if (viewLIZ4 != null && (layoutParams2 = viewLIZ4.getLayoutParams()) != null) {
                            float f = 10;
                            layoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            layoutParams3 = layoutParams2;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ3, layoutParams3);
                    }
                    if (((Number) LiveStickerClickAreaExperiment.LIZ.getValue()).intValue() == 2) {
                        TextView textView5 = (TextView) LIZ(R.id._2_4_res_0x7f0abe0c);
                        if (textView5 != null) {
                            textView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f061230));
                        }
                        ImageView imageView3 = (ImageView) LIZ(R.id.hdi);
                        if (imageView3 != null) {
                            imageView3.setImageResource(R.drawable.__res_0x7f082772);
                        }
                    } else {
                        TextView textView6 = (TextView) LIZ(R.id._2_4_res_0x7f0abe0c);
                        if (textView6 != null) {
                            textView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse));
                        }
                        ImageView imageView4 = (ImageView) LIZ(R.id.hdi);
                        if (imageView4 != null) {
                            imageView4.setImageResource(R.drawable.__res_0x7f082771);
                        }
                    }
                } else {
                    TextView textView7 = (TextView) LIZ(R.id._2_4_res_0x7f0abe0c);
                    if (textView7 != null) {
                        textView7.setTextSize(10.0f);
                    }
                    TextView textView8 = (TextView) LIZ(R.id._2_4_res_0x7f0abe0c);
                    if (textView8 != null) {
                        ViewExtensionFunctionsKt.setBold(textView8, false, true);
                    }
                    View viewLIZ5 = LIZ(R.id.hdi);
                    if (viewLIZ5 != null) {
                        View viewLIZ6 = LIZ(R.id.hdi);
                        if (viewLIZ6 != null && (layoutParams = viewLIZ6.getLayoutParams()) != null) {
                            float f2 = 8;
                            layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            layoutParams4 = layoutParams;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ5, layoutParams4);
                    }
                    TextView textView9 = (TextView) LIZ(R.id._2_4_res_0x7f0abe0c);
                    if (textView9 != null) {
                        textView9.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06122f));
                    }
                    ImageView imageView5 = (ImageView) LIZ(R.id.hdi);
                    if (imageView5 != null) {
                        imageView5.setImageResource(R.drawable.__res_0x7f082773);
                    }
                }
            } else {
                if (C225800nF.LIZ) {
                    View viewLIZ7 = LIZ(R.id.y2w);
                    if (viewLIZ7 != null) {
                        viewLIZ7.setVisibility(0);
                    }
                    IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
                    if (iAccountUserServiceUserService != null) {
                        curUser = iAccountUserServiceUserService.getCurUser();
                    } else {
                        curUser = null;
                    }
                    SmartImageView smartImageView = (SmartImageView) LIZ(R.id.o1e);
                    if (smartImageView != null) {
                        if (curUser != null && (avatarThumb = curUser.getAvatarThumb()) != null) {
                            urlList = avatarThumb.getUrlList();
                        }
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(urlList));
                        lightenImageRequestBuilderLoad.into(smartImageView);
                        lightenImageRequestBuilderLoad.display();
                    }
                    SmartImageView smartImageView2 = (SmartImageView) LIZ(R.id.o1f);
                    if (smartImageView2 != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(R.drawable.__res_0x7f0828d8);
                        lightenImageRequestBuilderLoad2.into(smartImageView2);
                        lightenImageRequestBuilderLoad2.display();
                    }
                    SimpleDraweeView simpleDraweeView = (SimpleDraweeView) LIZ(R.id.o09);
                    if (simpleDraweeView != null) {
                        if (!LiveStickerUIExperiment.LIZ() && !LiveStickerUIExperiment.LIZIZ()) {
                            i3 = R.drawable.__res_0x7f083121;
                        }
                        simpleDraweeView.setImageResource(i3);
                    }
                } else {
                    View viewLIZ8 = LIZ(R.id.y2w);
                    if (viewLIZ8 != null) {
                        viewLIZ8.setVisibility(8);
                    }
                }
                i2 = 8;
            }
            viewLIZ.setVisibility(i2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveNoticeStickerCoreView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        int i;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        long jLIZJ = C0M4U.LIZJ();
        LayoutInflater.from(context).inflate(getLayoutId(), this);
        View viewLIZ = LIZ(R.id.c9y);
        Resources resources = getResources();
        if (!LiveStickerUIExperiment.LIZJ()) {
            if (!LiveStickerUIExperiment.LIZ() && !LiveStickerUIExperiment.LIZIZ()) {
                i = R.drawable.__res_0x7f080528;
            } else {
                i = R.drawable.__res_0x7f084392;
            }
        } else {
            i = R.drawable.__res_0x7f084391;
        }
        viewLIZ.setBackground(resources.getDrawable(i));
        if (!LiveStickerUIExperiment.LIZJ()) {
            if (!LiveStickerUIExperiment.LIZ() && !LiveStickerUIExperiment.LIZIZ()) {
                ((TextView) LIZ(R.id.c9v)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060287));
                ((TextView) LIZ(R.id.c9w)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060287));
                ((TextView) LIZ(R.id.c93)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060287));
                ((TextView) LIZ(R.id.c92)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06123e));
                ((ImageView) LIZ(R.id.c90)).setImageResource(R.drawable.__res_0x7f08339c);
                LIZ(R.id.yzx).setBackgroundResource(R.drawable.__res_0x7f08063a);
            } else {
                ((TextView) LIZ(R.id.c9v)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse));
                ((TextView) LIZ(R.id.c9w)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse));
                ((TextView) LIZ(R.id.c93)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse));
                if (LiveStickerUIExperiment.LIZ()) {
                    ((TextView) LIZ(R.id.c92)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse));
                    ((ImageView) LIZ(R.id.c90)).setImageResource(R.drawable.__res_0x7f08339e);
                } else {
                    ((TextView) LIZ(R.id.c92)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f061230));
                    ((ImageView) LIZ(R.id.c90)).setImageResource(R.drawable.__res_0x7f08339d);
                }
                LIZ(R.id.yzx).setBackgroundResource(R.drawable.__res_0x7f083120);
            }
        } else {
            ((ImageView) LIZ(R.id.c90)).setImageResource(R.drawable.__res_0x7f084393);
        }
        setEconomyUI(this.c);
        setCurSelectTime(jLIZJ);
    }
}
