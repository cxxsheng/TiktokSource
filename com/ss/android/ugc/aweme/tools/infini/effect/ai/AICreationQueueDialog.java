package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.C0GOE;
import X.C0HQ8;
import X.C1261570ipE;
import X.C1776250wDM;
import X.C1G59;
import X.C418220GLh;
import X.C419290GPk;
import X.C430700Gnx;
import X.C817760Vvn;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.drawable.RotatingDrawable;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationQueueMobParams;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcPromptStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.property.AICreationLoraUgcRefImage;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.aweme.widget.CenterImageSpan;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS185S1100000_9;
import kotlin.jvm.internal.ALambdaS3S1300100_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes2.dex */
public final class AICreationQueueDialog extends Dialog {
    public static final C430700Gnx Companion = new Object() { // from class: X.0Gnx
    };
    public View back;
    public final DialogInterface.OnKeyListener backKeyListener;
    public Boolean callInnerDismiss;
    public QueueState currentState;
    public final Effect effect;
    public long enterTime;
    public ConstraintLayout frameContainer;
    public final boolean hasRefImg;
    public SmartImageView image;
    public final String imagePath;
    public TextView keywords;
    public LottieAnimationView lottie;
    public TextView message;
    public final AICreationQueueMobParams mobParams;
    public TextView okBtn;
    public View okBtnContainer;
    public RotatingDrawable okBtnDrawable;
    public C0GOE onCancelViewListener;
    public TextView state;
    public ImageView stateIcon;
    public TextView title;
    public final LoraUgcPrompt ugcPrompts;

    public void com_ss_android_ugc_aweme_tools_infini_effect_ai_AICreationQueueDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_tools_infini_effect_ai_AICreationQueueDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_tools_infini_effect_ai_AICreationQueueDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_tools_infini_effect_ai_AICreationQueueDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_tools_infini_effect_ai_AICreationQueueDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_tools_infini_effect_ai_AICreationQueueDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_tools_infini_effect_ai_AICreationQueueDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final QueueState getQueueState() {
        return this.currentState;
    }

    private final void cancelLottieAnim() {
        LottieAnimationView lottieAnimationView = this.lottie;
        LottieAnimationView lottieAnimationView2 = null;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lottie");
            lottieAnimationView = null;
        }
        lottieAnimationView.cancelAnimation();
        LottieAnimationView lottieAnimationView3 = this.lottie;
        if (lottieAnimationView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lottie");
        } else {
            lottieAnimationView2 = lottieAnimationView3;
        }
        lottieAnimationView2.setVisibility(8);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        RotatingDrawable rotatingDrawable = this.okBtnDrawable;
        if (rotatingDrawable != null && rotatingDrawable.isRunning()) {
            RotatingDrawable rotatingDrawable2 = this.okBtnDrawable;
            if (rotatingDrawable2 != null) {
                rotatingDrawable2.stop();
            }
            this.okBtnDrawable = null;
        }
        cancelLottieAnim();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_tools_infini_effect_ai_AICreationQueueDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_tools_infini_effect_ai_AICreationQueueDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(AICreationQueueDialog aICreationQueueDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(aICreationQueueDialog, false);
        }
        aICreationQueueDialog.com_ss_android_ugc_aweme_tools_infini_effect_ai_AICreationQueueDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_tools_infini_effect_ai_AICreationQueueDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(AICreationQueueDialog aICreationQueueDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(aICreationQueueDialog, true);
        }
        aICreationQueueDialog.com_ss_android_ugc_aweme_tools_infini_effect_ai_AICreationQueueDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_tools_infini_effect_ai_AICreationQueueDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(AICreationQueueDialog aICreationQueueDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(aICreationQueueDialog, false);
        }
        aICreationQueueDialog.com_ss_android_ugc_aweme_tools_infini_effect_ai_AICreationQueueDialog__onStop$___twin___();
    }

    private final void setBtnText(String str) {
        TextView textView = this.okBtn;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("okBtn");
            textView = null;
        }
        textView.setText(str);
    }

    private final void setMessage(String str) {
        TextView textView = this.message;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("message");
            textView = null;
        }
        textView.setText(str);
    }

    private final void setMessage(Spanned spanned) {
        TextView textView = this.message;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("message");
            textView = null;
        }
        textView.setText(spanned);
    }

    private final void showBtn(boolean z) {
        int i;
        View view = this.okBtnContainer;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("okBtnContainer");
            view = null;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }

    public final Spanned fromHtml(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        if (Build.VERSION.SDK_INT >= 24) {
            Spanned spannedFromHtml = Html.fromHtml(str, 63);
            Intrinsics.checkNotNull(spannedFromHtml);
            return spannedFromHtml;
        }
        Spanned spannedFromHtml2 = Html.fromHtml(str);
        Intrinsics.checkNotNull(spannedFromHtml2);
        return spannedFromHtml2;
    }

    private final void setMessage(Spannable spannable) {
        TextView textView = this.message;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("message");
            textView = null;
        }
        textView.setText(spannable);
    }

    private final void setTopMargin(int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View view = this.back;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("back");
            view = null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = i;
            View view3 = this.back;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("back");
            } else {
                view2 = view3;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams);
        }
    }

    public final void setImageExternal(List<String> list) {
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(list));
        CircleOptions.Builder builder = new CircleOptions.Builder();
        builder.cornersRadius(UIUtils.dip2Px(24.0f));
        lightenImageRequestBuilderLoad.circle(builder.build());
        SmartImageView smartImageView = this.image;
        if (smartImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("image");
            smartImageView = null;
        }
        lightenImageRequestBuilderLoad.into(smartImageView);
        lightenImageRequestBuilderLoad.display();
    }

    public final void exitDialog(String str) {
        boolean z;
        C0GOE c0goe = this.onCancelViewListener;
        if (c0goe != null) {
            View view = this.back;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("back");
                view = null;
            }
            if (this.currentState == QueueState.Success) {
                z = true;
            } else {
                z = false;
            }
            c0goe.LIZ(view, z);
        }
        if (Intrinsics.areEqual(this.callInnerDismiss, Boolean.TRUE)) {
            Log.INSTANCE.d("wht", "call inner dismiss");
            dismiss();
        }
        QueueState queueState = this.currentState;
        if (queueState != null) {
            mobExit(queueState, str, System.currentTimeMillis() - this.enterTime, this.mobParams);
        }
    }

    public final void setImageExternal(String str) {
        if (str != null && str.length() != 0) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new File(str));
            CircleOptions.Builder builder = new CircleOptions.Builder();
            builder.cornersRadius(UIUtils.dip2Px(24.0f));
            lightenImageRequestBuilderLoad.circle(builder.build());
            SmartImageView smartImageView = this.image;
            if (smartImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("image");
                smartImageView = null;
            }
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
        }
    }

    private final void enableBtn(boolean z) {
        int i;
        View view = this.okBtnContainer;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("okBtnContainer");
            view = null;
        }
        view.setClickable(z);
        TextView textView = this.okBtn;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("okBtn");
            textView = null;
        }
        if (z) {
            i = -15329245;
        } else {
            i = 857085987;
        }
        textView.setTextColor(i);
        if (z) {
            RotatingDrawable rotatingDrawable = this.okBtnDrawable;
            if (rotatingDrawable != null && rotatingDrawable.isRunning()) {
                RotatingDrawable rotatingDrawable2 = this.okBtnDrawable;
                if (rotatingDrawable2 != null) {
                    rotatingDrawable2.stop();
                }
                this.okBtnDrawable = null;
            }
            TextView textView2 = this.okBtn;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("okBtn");
                textView2 = null;
            }
            textView2.setCompoundDrawables(null, null, null, null);
            return;
        }
        RotatingDrawable rotatingDrawable3 = new RotatingDrawable(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f0816c3));
        this.okBtnDrawable = rotatingDrawable3;
        rotatingDrawable3.setTint(857085987);
        rotatingDrawable3.setBounds(0, 0, (int) UIUtils.dip2Px(17.0f), (int) UIUtils.dip2Px(17.0f));
        TextView textView3 = this.okBtn;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("okBtn");
            textView3 = null;
        }
        textView3.setCompoundDrawablePadding((int) UIUtils.dip2Px(9.5f));
        textView3.setCompoundDrawables(this.okBtnDrawable, null, null, null);
        RotatingDrawable rotatingDrawable4 = this.okBtnDrawable;
        if (rotatingDrawable4 == null) {
            return;
        }
        rotatingDrawable4.start();
    }

    private final List<Pair<String, String>> getTimeString(Object obj) {
        Long l;
        if (obj instanceof Long) {
            l = (Long) obj;
        } else {
            l = null;
        }
        if (l != null && l.longValue() >= 60000) {
            if (l.longValue() <= 3600000) {
                return CollectionsKt__CollectionsJVMKt.listOf(new Pair(String.valueOf((l.longValue() / 1000) / 60), "分钟"));
            }
            long j = 1000;
            long j2 = 60;
            long jLongValue = ((l.longValue() / j) / j2) / j2;
            long jLongValue2 = ((l.longValue() - (((jLongValue * j) * j2) * j2)) / j) / j2;
            if (jLongValue2 > 0) {
                return CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{new Pair(String.valueOf(jLongValue), "小时"), new Pair(String.valueOf(jLongValue2), "分钟")});
            }
            return CollectionsKt__CollectionsJVMKt.listOf(new Pair(String.valueOf(jLongValue), "小时"));
        }
        return CollectionsKt__CollectionsJVMKt.listOf(new Pair(ProfileManager.VERSION, "分钟"));
    }

    private final void setImage(String str) {
        boolean z;
        String propId;
        List<String> url_list;
        UrlModel urlModel;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("queue image path = ");
            sb.append(str);
            sb.append(", isExists = ");
            sb.append(C0HQ8.LJIILL(str));
            C1G59.LJIILJJIL(c1776250wDM, "ai_creation_async", StringBuilderCache.release(sb));
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new File(str));
            CircleOptions.Builder builder = new CircleOptions.Builder();
            builder.cornersRadius(UIUtils.dip2Px(24.0f));
            lightenImageRequestBuilderLoad.circle(builder.build());
            SmartImageView smartImageView = this.image;
            if (smartImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("image");
                smartImageView = null;
            }
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
        } else {
            Effect effect = this.effect;
            if (effect != null) {
                List<UrlModel> covers = effect.getCovers();
                if (covers != null && (urlModel = (UrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) covers)) != null) {
                    url_list = urlModel.getUrl_list();
                } else {
                    url_list = null;
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(new BaseImageUrlModel(url_list));
                CircleOptions.Builder builder2 = new CircleOptions.Builder();
                builder2.cornersRadius(UIUtils.dip2Px(24.0f));
                lightenImageRequestBuilderLoad2.circle(builder2.build());
                SmartImageView smartImageView2 = this.image;
                if (smartImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("image");
                    smartImageView2 = null;
                }
                lightenImageRequestBuilderLoad2.into(smartImageView2);
                lightenImageRequestBuilderLoad2.display();
            } else {
                AICreationQueueMobParams aICreationQueueMobParams = this.mobParams;
                if (aICreationQueueMobParams != null && (propId = aICreationQueueMobParams.getPropId()) != null) {
                    ThreadExtensionKt.LIZIZ(new ALambdaS185S1100000_9(propId, this, 9));
                }
            }
        }
        ThreadExtensionKt.postOnUIThread(0L, new ALambdaS840S0100000_9(this, 340));
    }

    private final void setKeywords(boolean z) {
        LoraUgcPrompt loraUgcPrompt;
        List<AigcPromptStruct> ugcTextImpl;
        String strJoinToString$default;
        boolean z2;
        String strJoinToString$default2;
        String string;
        List<AigcPromptStruct> ugcTextImpl2;
        List<AigcPromptStruct> ugcTextImpl3;
        TextView textView = null;
        if (AICreationLoraUgcRefImage.LIZ()) {
            if (z) {
                LoraUgcPrompt loraUgcPrompt2 = this.ugcPrompts;
                if (loraUgcPrompt2 != null && (ugcTextImpl3 = loraUgcPrompt2.getUgcTextImpl()) != null && !ugcTextImpl3.isEmpty()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                boolean z3 = !z2;
                LoraUgcPrompt loraUgcPrompt3 = this.ugcPrompts;
                if (loraUgcPrompt3 != null && (ugcTextImpl2 = loraUgcPrompt3.getUgcTextImpl()) != null) {
                    strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(ugcTextImpl2, "，", null, null, 0, null, AFLambdaS362S0000000_9.get$arr$(498), 30, null);
                } else {
                    strJoinToString$default2 = null;
                }
                if (z3) {
                    if (this.hasRefImg) {
                        string = getContext().getString(R.string.__res_0x7f110487, strJoinToString$default2);
                    } else {
                        string = getContext().getString(R.string.__res_0x7f110484, strJoinToString$default2);
                    }
                } else if (this.hasRefImg) {
                    string = getContext().getString(R.string.__res_0x7f110485);
                } else {
                    string = null;
                }
                TextView textView2 = this.keywords;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("keywords");
                    textView2 = null;
                }
                textView2.setVisibility(4);
                if (string != null && string.length() != 0) {
                    TextView textView3 = this.keywords;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("keywords");
                        textView3 = null;
                    }
                    textView3.setLineSpacing(0.0f, 1.2f);
                    TextView textView4 = this.keywords;
                    if (textView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("keywords");
                        textView4 = null;
                    }
                    SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder("  ").append((CharSequence) string);
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    spannableStringBuilderAppend.setSpan(new CenterImageSpan(context, R.drawable.__res_0x7f08036d), 0, 1, 33);
                    textView4.setText(spannableStringBuilderAppend);
                    TextView textView5 = this.keywords;
                    if (textView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("keywords");
                    } else {
                        textView = textView5;
                    }
                    TimonTransmit.android_view_View_post(textView, new Runnable() { // from class: X.0Gnv
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            TextView textView6 = this.a.keywords;
                            TextView textView7 = null;
                            if (textView6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("keywords");
                                textView6 = null;
                            }
                            if (textView6.getLineCount() == 1) {
                                TextView textView8 = this.a.keywords;
                                if (textView8 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("keywords");
                                    textView8 = null;
                                }
                                textView8.setGravity(17);
                            }
                            TextView textView9 = this.a.keywords;
                            if (textView9 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("keywords");
                            } else {
                                textView7 = textView9;
                            }
                            textView7.setVisibility(0);
                        }
                    });
                    return;
                }
                return;
            }
            TextView textView6 = this.keywords;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keywords");
            } else {
                textView = textView6;
            }
            textView.setVisibility(4);
            return;
        }
        if (z && (loraUgcPrompt = this.ugcPrompts) != null && (ugcTextImpl = loraUgcPrompt.getUgcTextImpl()) != null && (!ugcTextImpl.isEmpty())) {
            TextView textView7 = this.keywords;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keywords");
                textView7 = null;
            }
            textView7.setVisibility(4);
            TextView textView8 = this.keywords;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keywords");
                textView8 = null;
            }
            textView8.setLineSpacing(0.0f, 1.2f);
            TextView textView9 = this.keywords;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keywords");
                textView9 = null;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("  ");
            List<AigcPromptStruct> ugcTextImpl4 = this.ugcPrompts.getUgcTextImpl();
            if (ugcTextImpl4 != null) {
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(ugcTextImpl4, "，", null, null, 0, null, AFLambdaS362S0000000_9.get$arr$(497), 30, null);
            } else {
                strJoinToString$default = null;
            }
            SpannableStringBuilder spannableStringBuilderAppend2 = spannableStringBuilder.append((CharSequence) strJoinToString$default);
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            spannableStringBuilderAppend2.setSpan(new CenterImageSpan(context2, R.drawable.__res_0x7f08036d), 0, 1, 33);
            textView9.setText(spannableStringBuilderAppend2);
            TextView textView10 = this.keywords;
            if (textView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keywords");
            } else {
                textView = textView10;
            }
            TimonTransmit.android_view_View_post(textView, new Runnable() { // from class: X.0Gnw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TextView textView11 = this.a.keywords;
                    TextView textView12 = null;
                    if (textView11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("keywords");
                        textView11 = null;
                    }
                    if (textView11.getLineCount() == 1) {
                        TextView textView13 = this.a.keywords;
                        if (textView13 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("keywords");
                            textView13 = null;
                        }
                        textView13.setGravity(17);
                    }
                    TextView textView14 = this.a.keywords;
                    if (textView14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("keywords");
                    } else {
                        textView12 = textView14;
                    }
                    textView12.setVisibility(0);
                }
            });
            return;
        }
        TextView textView11 = this.keywords;
        if (textView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keywords");
        } else {
            textView = textView11;
        }
        textView.setVisibility(4);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        String name;
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d020c);
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            window.setAttributes(attributes);
        }
        View viewFindViewById = findViewById(R.id._4_res_0x7f0a061f);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.back = viewFindViewById;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 4251));
        View viewFindViewById2 = findViewById(R.id._d);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.title = (TextView) viewFindViewById2;
        Effect effect = this.effect;
        if (effect != null && (name = effect.getName()) != null) {
            TextView textView = this.title;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_TITLE);
                textView = null;
            }
            textView.setText(name);
        }
        View viewFindViewById3 = findViewById(R.id._7_res_0x7f0a0622);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.frameContainer = (ConstraintLayout) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id._9_res_0x7f0a0624);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.image = (SmartImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.___res_0x7f0a0628);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.lottie = (LottieAnimationView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id._b);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById6;
        this.state = textView2;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("state");
            textView2 = null;
        }
        textView2.getPaint().setFakeBoldText(true);
        View viewFindViewById7 = findViewById(R.id._8_res_0x7f0a0623);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.stateIcon = (ImageView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id._a);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.message = (TextView) viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id._5_res_0x7f0a0620);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.okBtn = (TextView) viewFindViewById9;
        View viewFindViewById10 = findViewById(R.id._6_res_0x7f0a0621);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.okBtnContainer = viewFindViewById10;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById10, new ACListenerS40S0100000_2(this, 4252));
        View viewFindViewById11 = findViewById(R.id.___res_0x7f0a0626);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.keywords = (TextView) viewFindViewById11;
        setTopMargin(C817760Vvn.LIZJ(R.dimen.__res_0x7f0706fc));
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        setOnKeyListener(this.backKeyListener);
        setImage(this.imagePath);
        this.enterTime = System.currentTimeMillis();
    }

    public final void setOnCancelViewListener(C0GOE c0goe, Boolean bool) {
        this.onCancelViewListener = c0goe;
        this.callInnerDismiss = bool;
    }

    private final void mobState(QueueState queueState, AICreationQueueMobParams aICreationQueueMobParams) {
        CreativeMonitorExperiment.LJII("enter_ai_create_queue", new ALambdaS482S0200000_9(aICreationQueueMobParams, queueState, 204));
    }

    private final void setState(Spanned spanned, Integer num) {
        TextView textView = this.state;
        ImageView imageView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("state");
            textView = null;
        }
        textView.setText(spanned);
        if (num != null) {
            num.intValue();
            ImageView imageView2 = this.stateIcon;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateIcon");
            } else {
                imageView = imageView2;
            }
            imageView.setImageResource(num.intValue());
            return;
        }
        ImageView imageView3 = this.stateIcon;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateIcon");
        } else {
            imageView = imageView3;
        }
        imageView.setVisibility(8);
    }

    private final void setState(String str, Integer num) {
        TextView textView = this.state;
        ImageView imageView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("state");
            textView = null;
        }
        textView.setText(str);
        if (num != null) {
            num.intValue();
            ImageView imageView2 = this.stateIcon;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateIcon");
            } else {
                imageView = imageView2;
            }
            imageView.setImageResource(num.intValue());
            return;
        }
        ImageView imageView3 = this.stateIcon;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateIcon");
        } else {
            imageView = imageView3;
        }
        imageView.setVisibility(8);
    }

    private final Spannable getSuccessTip(String str, String str2, List<Pair<String, String>> list) {
        String aiType;
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aitype : ");
        AICreationQueueMobParams aICreationQueueMobParams = this.mobParams;
        if (aICreationQueueMobParams != null) {
            aiType = aICreationQueueMobParams.getAiType();
        } else {
            aiType = null;
        }
        sb.append(aiType);
        log.d("wht", StringBuilderCache.release(sb));
        if (list.size() == 2) {
            int length = list.get(0).getFirst().length();
            int length2 = list.get(1).getFirst().length();
            int length3 = str.length() + length + 4;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(list.get(0).getFirst());
            sb2.append(' ');
            sb2.append(list.get(0).getSecond());
            sb2.append(' ');
            sb2.append(list.get(1).getFirst());
            sb2.append(' ');
            sb2.append(list.get(1).getSecond());
            spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb2));
            if (str2 != null) {
                spannableStringBuilder.append((CharSequence) str2);
            }
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-1), str.length(), str.length() + length, 33);
            spannableStringBuilder.setSpan(new StyleSpan(1), str.length(), str.length() + length, 33);
            int i = length2 + length3;
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-1), length3, i, 33);
            spannableStringBuilder.setSpan(new StyleSpan(1), length3, i, 33);
            return spannableStringBuilder;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str);
        sb3.append(list.get(0).getFirst());
        sb3.append(' ');
        sb3.append(list.get(0).getSecond());
        spannableStringBuilder2.append((CharSequence) StringBuilderCache.release(sb3));
        if (str2 != null) {
            spannableStringBuilder2.append((CharSequence) str2);
        }
        int length4 = list.get(0).getFirst().length();
        spannableStringBuilder2.setSpan(new ForegroundColorSpan(-1), str.length(), str.length() + length4, 33);
        spannableStringBuilder2.setSpan(new StyleSpan(1), str.length(), str.length() + length4, 33);
        return spannableStringBuilder2;
    }

    public final void setQueueState(QueueState state, Object obj, boolean z) {
        String string;
        Intrinsics.checkNotNullParameter(state, "state");
        this.currentState = state;
        switch (C418220GLh.LIZ[state.ordinal()]) {
            case 1:
                setState("正在制作中...", (Integer) null);
                setMessage("正在预估等待时间");
                enableBtn(false);
                setBtnText("制作完成后通知我");
                showBtn(true);
                setKeywords(false);
                break;
            case 2:
                cancelLottieAnim();
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                setState(C419290GPk.LIZ(context, state.getCode(), state.getDescription()), (Integer) null);
                setMessage("");
                enableBtn(true);
                setBtnText("我知道了");
                showBtn(true);
                setKeywords(false);
                break;
            case 3:
                setState("正在制作中...", (Integer) null);
                String description = state.getDescription();
                if (StringExtKt.isNotNullOrEmpty(description) && description != null) {
                    Log log = Log.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("SameStyleRunning server logic ");
                    sb.append(state.getDescription());
                    log.d("lora_portrait", StringBuilderCache.release(sb));
                    setMessage(fromHtml(description));
                } else {
                    setMessage(getSuccessTip("预计需要 ", "，你也可以前往草稿箱查看", getTimeString(obj)));
                }
                enableBtn(true);
                setBtnText("制作完成后通知我");
                showBtn(true);
                setKeywords(true);
                break;
            case 4:
                setState("正在制作中...", (Integer) null);
                String description2 = state.getDescription();
                if (StringExtKt.isNotNullOrEmpty(description2) && description2 != null) {
                    Log log2 = Log.INSTANCE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("success server logic ");
                    sb2.append(state.getDescription());
                    log2.d("lora_portrait", StringBuilderCache.release(sb2));
                    setMessage(fromHtml(description2));
                } else {
                    setMessage(getSuccessTip("预计需要 ", "，请耐心等待，\n你也可以前往草稿箱查看", getTimeString(obj)));
                }
                enableBtn(true);
                setBtnText("制作完成后通知我");
                showBtn(true);
                setKeywords(true);
                break;
            case 5:
                setState("正在制作中...", (Integer) null);
                String description3 = state.getDescription();
                if (StringExtKt.isNotNullOrEmpty(description3) && description3 != null) {
                    Log log3 = Log.INSTANCE;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("query server logic ");
                    sb3.append(state.getDescription());
                    log3.d("lora_portrait", StringBuilderCache.release(sb3));
                    setMessage(fromHtml(description3));
                } else {
                    setMessage(getSuccessTip("预计需要 ", null, getTimeString(obj)));
                }
                enableBtn(true);
                setBtnText("我知道了");
                showBtn(true);
                setKeywords(true);
                break;
            case 6:
                cancelLottieAnim();
                String description4 = state.getDescription();
                if (StringExtKt.isNotNullOrEmpty(description4) && description4 != null) {
                    Log log4 = Log.INSTANCE;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("CountLimit server logic ");
                    sb4.append(state.getDescription());
                    log4.d("lora_portrait", StringBuilderCache.release(sb4));
                    setState(fromHtml(description4), (Integer) null);
                    setMessage("");
                } else {
                    if (obj == null || (string = obj.toString()) == null) {
                        string = "已达体验次数上限";
                    }
                    setState(string, (Integer) null);
                    setMessage("明天再试试吧");
                }
                enableBtn(true);
                setBtnText("我知道了");
                showBtn(true);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (z) {
            mobState(state, this.mobParams);
        }
    }

    private final void mobExit(QueueState queueState, String str, long j, AICreationQueueMobParams aICreationQueueMobParams) {
        CreativeMonitorExperiment.LJII("exit_ai_create_queue", new ALambdaS3S1300100_9(queueState, str, this, aICreationQueueMobParams, j, 1));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationQueueDialog(Context context, String imagePath, AICreationQueueMobParams aICreationQueueMobParams, Effect effect, LoraUgcPrompt loraUgcPrompt, boolean z) {
        super(context, R.style.__res_0x7f120485);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        this.imagePath = imagePath;
        this.mobParams = aICreationQueueMobParams;
        this.effect = effect;
        this.ugcPrompts = loraUgcPrompt;
        this.hasRefImg = z;
        this.backKeyListener = new DialogInterface.OnKeyListener() { // from class: X.04vU
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (i == 4) {
                    this.a.exitDialog("back");
                    return true;
                }
                return false;
            }
        };
    }
}
