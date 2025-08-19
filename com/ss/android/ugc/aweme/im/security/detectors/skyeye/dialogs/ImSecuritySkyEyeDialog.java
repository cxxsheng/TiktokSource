package com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs;

import X.C15K5;
import X.C1707880uR5;
import X.C1751510vZS;
import X.C1833610xhs;
import X.C1866710yZG;
import X.C194978119x;
import Y.ACListenerS14S1200000_34;
import Y.ACListenerS79S0100000_42;
import android.net.Uri;
import android.os.Bundle;
import android.text.Spannable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.AudioConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityConfigParam;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityInterventionConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.ImSecuritySkyEyeDialog;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.exview.ExView;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public abstract class ImSecuritySkyEyeDialog extends ImBaseSecuritySkyEyeDialog {
    public static final C15K5 Companion = new Object() { // from class: X.15K5
    };
    public DuxTextView actionButton1;
    public DuxTextView actionButton2;
    public String actionButtonText;
    public C1751510vZS audioDelegate;
    public String audioPath;
    public View buttonContainer;
    public AppCompatCheckBox checkBox1;
    public final List<Integer> checkboxResIds;
    public DuxImageView closeImgView;
    public long conversationId;
    public int curId;
    public int curSelectedNextDialogId;
    public DuxTextView descView;
    public String extra;
    public boolean isGroupChat;
    public AppCompatCheckBox lastCheckedBox;
    public int lastDialogId;
    public int level;
    public ImSecurityInterventionConfig param;
    public DuxTextView titleView;
    public SimpleDraweeView topImgView;

    @Override // com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.ImBaseSecuritySkyEyeDialog
    public int layoutId() {
        return R.layout.__res_0x7f0d17a6;
    }

    public final DuxTextView getActionButton1() {
        return this.actionButton1;
    }

    public final DuxTextView getActionButton2() {
        return this.actionButton2;
    }

    public final String getActionButtonText() {
        return this.actionButtonText;
    }

    public final C1751510vZS getAudioDelegate() {
        return this.audioDelegate;
    }

    public final String getAudioPath() {
        return this.audioPath;
    }

    public final View getButtonContainer() {
        return this.buttonContainer;
    }

    public final AppCompatCheckBox getCheckBox1() {
        return this.checkBox1;
    }

    public final List<Integer> getCheckboxResIds() {
        return this.checkboxResIds;
    }

    public final DuxImageView getCloseImgView() {
        return this.closeImgView;
    }

    public final long getConversationId() {
        return this.conversationId;
    }

    public final int getCurId() {
        return this.curId;
    }

    public final int getCurSelectedNextDialogId() {
        return this.curSelectedNextDialogId;
    }

    public final DuxTextView getDescView() {
        return this.descView;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final AppCompatCheckBox getLastCheckedBox() {
        return this.lastCheckedBox;
    }

    public final int getLastDialogId() {
        return this.lastDialogId;
    }

    public final int getLevel() {
        return this.level;
    }

    public final ImSecurityInterventionConfig getParam() {
        return this.param;
    }

    public final DuxTextView getTitleView() {
        return this.titleView;
    }

    public final SimpleDraweeView getTopImgView() {
        return this.topImgView;
    }

    public final boolean isGroupChat() {
        return this.isGroupChat;
    }

    public final int getToastId() {
        Integer numLJI;
        ImSecurityInterventionConfig imSecurityInterventionConfig = this.param;
        if (imSecurityInterventionConfig != null && (numLJI = imSecurityInterventionConfig.LJI()) != null) {
            return numLJI.intValue();
        }
        return -1;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        C1833610xhs c1833610xhs;
        super.onPause();
        C1751510vZS c1751510vZS = this.audioDelegate;
        if (c1751510vZS != null && (c1833610xhs = c1751510vZS.LJII) != null) {
            c1833610xhs.LJIILL("onStop", true);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        C1833610xhs c1833610xhs;
        super.onStop();
        C1751510vZS c1751510vZS = this.audioDelegate;
        if (c1751510vZS != null && (c1833610xhs = c1751510vZS.LJII) != null) {
            c1833610xhs.LJIILL("onStop", true);
        }
    }

    public ImSecuritySkyEyeDialog() {
        this.level = -1;
        this.lastDialogId = -1;
        this.curId = -1;
        this.checkboxResIds = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id.ir__res_0x7f0a3c65), Integer.valueOf(R.id.xko), Integer.valueOf(R.id._0g5_res_0x7f0aac85), Integer.valueOf(R.id.jik)});
        this.actionButtonText = "";
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getMobWindowType() {
        /*
            r2 = this;
            com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityInterventionConfig r0 = r2.param
            if (r0 == 0) goto L22
            java.lang.Boolean r1 = r0.LJ()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r1 = 1
            if (r0 == 0) goto L22
            com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityInterventionConfig r0 = r2.param
            if (r0 == 0) goto L22
            java.lang.Integer r0 = r0.LJIIJ()
            if (r0 == 0) goto L22
            int r0 = r0.intValue()
            if (r0 != r1) goto L22
        L21:
            return r1
        L22:
            com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityInterventionConfig r0 = r2.param
            if (r0 == 0) goto L44
            java.lang.Boolean r1 = r0.LJ()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L44
            com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityInterventionConfig r0 = r2.param
            r1 = 2
            if (r0 == 0) goto L44
            java.lang.Integer r0 = r0.LJIIJ()
            if (r0 == 0) goto L44
            int r0 = r0.intValue()
            if (r0 != r1) goto L44
            return r1
        L44:
            com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityInterventionConfig r0 = r2.param
            if (r0 == 0) goto L66
            java.lang.Boolean r1 = r0.LJ()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
        L52:
            r1 = 3
            if (r0 == 0) goto L21
            com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityInterventionConfig r0 = r2.param
            if (r0 == 0) goto L21
            java.lang.Integer r0 = r0.LJIIJ()
            if (r0 == 0) goto L21
            int r0 = r0.intValue()
            if (r0 != r1) goto L21
            return r1
        L66:
            r0 = 0
            goto L52
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.ImSecuritySkyEyeDialog.getMobWindowType():int");
    }

    @Override // com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.ImBaseSecuritySkyEyeDialog
    public void mobActivityFinish() throws JSONException {
        long jLongValue;
        Float fValueOf;
        String str;
        AudioConfig audioConfigLIZ;
        Long lLIZ;
        if (!TextUtils.isEmpty(this.audioPath)) {
            ImSecurityInterventionConfig imSecurityInterventionConfig = this.param;
            if (imSecurityInterventionConfig != null && (audioConfigLIZ = imSecurityInterventionConfig.LIZ()) != null && (lLIZ = audioConfigLIZ.LIZ()) != null) {
                jLongValue = lLIZ.longValue();
            } else {
                jLongValue = 0;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(jLongValue / 1000.0f);
            sb.append(',');
            C1751510vZS c1751510vZS = this.audioDelegate;
            if (c1751510vZS != null) {
                fValueOf = Float.valueOf(c1751510vZS.LJIIIZ);
            } else {
                fValueOf = null;
            }
            sb.append(fValueOf);
            String strRelease = StringBuilderCache.release(sb);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("toast_id", getToastId());
            jSONObject.put("window_type", getMobWindowType());
            if (this.isGroupChat) {
                str = "group";
            } else {
                str = "private";
            }
            jSONObject.put("chat_type", str);
            jSONObject.put("conversation_id", this.conversationId);
            jSONObject.put("action_type", "play_audio");
            jSONObject.put("report_value", strRelease);
            jSONObject.put("skyeye_extra", this.extra);
            C1866710yZG.LJI("im_warning_window", jSONObject);
        }
    }

    public final void setActionButton1(DuxTextView duxTextView) {
        this.actionButton1 = duxTextView;
    }

    public final void setActionButton2(DuxTextView duxTextView) {
        this.actionButton2 = duxTextView;
    }

    public final void setAudioDelegate(C1751510vZS c1751510vZS) {
        this.audioDelegate = c1751510vZS;
    }

    public final void setAudioPath(String str) {
        this.audioPath = str;
    }

    public final void setButtonContainer(View view) {
        this.buttonContainer = view;
    }

    public final void setCheckBox1(AppCompatCheckBox appCompatCheckBox) {
        this.checkBox1 = appCompatCheckBox;
    }

    public final void setCloseImgView(DuxImageView duxImageView) {
        this.closeImgView = duxImageView;
    }

    public final void setConversationId(long j) {
        this.conversationId = j;
    }

    public final void setCurId(int i) {
        this.curId = i;
    }

    public final void setCurSelectedNextDialogId(int i) {
        this.curSelectedNextDialogId = i;
    }

    public final void setDescView(DuxTextView duxTextView) {
        this.descView = duxTextView;
    }

    public final void setExtra(String str) {
        this.extra = str;
    }

    public final void setGroupChat(boolean z) {
        this.isGroupChat = z;
    }

    public final void setLastCheckedBox(AppCompatCheckBox appCompatCheckBox) {
        this.lastCheckedBox = appCompatCheckBox;
    }

    public final void setLastDialogId(int i) {
        this.lastDialogId = i;
    }

    public final void setLevel(int i) {
        this.level = i;
    }

    public final void setParam(ImSecurityInterventionConfig imSecurityInterventionConfig) {
        this.param = imSecurityInterventionConfig;
    }

    public final void setTitleView(DuxTextView duxTextView) {
        this.titleView = duxTextView;
    }

    public final void setTopImgView(SimpleDraweeView simpleDraweeView) {
        this.topImgView = simpleDraweeView;
    }

    public final void setActionButtonText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.actionButtonText = str;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        ImSecurityInterventionConfig imSecurityInterventionConfig = this.param;
        if (imSecurityInterventionConfig != null) {
            outState.putParcelable("param", imSecurityInterventionConfig);
        }
        outState.putInt("level", this.level);
    }

    private final void initCloseView(View view) {
        this.closeImgView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cjk);
        ImSecurityInterventionConfig imSecurityInterventionConfig = this.param;
        if (imSecurityInterventionConfig != null && Intrinsics.areEqual(imSecurityInterventionConfig.LIZLLL(), Boolean.TRUE)) {
            DuxImageView duxImageView = this.closeImgView;
            if (duxImageView != null) {
                duxImageView.setVisibility(0);
            }
            DuxImageView duxImageView2 = this.closeImgView;
            if (duxImageView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView2, new ACListenerS79S0100000_42(this, 38));
                return;
            }
            return;
        }
        DuxImageView duxImageView3 = this.closeImgView;
        if (duxImageView3 == null) {
            return;
        }
        duxImageView3.setVisibility(8);
    }

    private final void adjustViewMargin(View view) {
        this.checkBox1 = (AppCompatCheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ir__res_0x7f0a3c65);
        this.buttonContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a3o);
        ImSecurityInterventionConfig imSecurityInterventionConfig = this.param;
        if (imSecurityInterventionConfig != null && Intrinsics.areEqual(imSecurityInterventionConfig.LJ(), Boolean.TRUE)) {
            setLayoutMarinTop(this.titleView, R.dimen.__res_0x7f0706db);
            setLayoutMarinTop(this.descView, R.dimen.__res_0x7f0706d9);
            setLayoutMarinTop(this.buttonContainer, R.dimen.__res_0x7f0706d7);
        } else {
            setLayoutMarinTop(this.titleView, R.dimen.__res_0x7f0706dc);
            setLayoutMarinTop(this.descView, R.dimen.__res_0x7f0706d5);
            setLayoutMarinTop(this.buttonContainer, R.dimen.__res_0x7f0706d3);
        }
    }

    private final void initCheckBoxView(View view) {
        boolean zAreEqual;
        Iterator<T> it = this.checkboxResIds.iterator();
        while (it.hasNext()) {
            AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, ((Number) it.next()).intValue());
            ImSecurityInterventionConfig imSecurityInterventionConfig = this.param;
            if (imSecurityInterventionConfig != null) {
                zAreEqual = Intrinsics.areEqual(imSecurityInterventionConfig.LJ(), Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            if (zAreEqual) {
                appCompatCheckBox.setTextSize(1, 13.0f);
                appCompatCheckBox.setButtonDrawable(R.drawable.im_checkbox_picture_selector);
                appCompatCheckBox.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(appCompatCheckBox.getContext().getResources(), R.color.TextReverse3));
                appCompatCheckBox.setPadding(appCompatCheckBox.getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0706da), 0, 0, 0);
            } else {
                appCompatCheckBox.setTextSize(1, 15.0f);
                appCompatCheckBox.setButtonDrawable(R.drawable.im_checkbox_selector);
            }
        }
    }

    private final void initContentView(DuxTextView duxTextView) {
        String strLJIIIIZZ;
        boolean zAreEqual;
        int i;
        String strLJIIIIZZ2;
        ImSecurityInterventionConfig imSecurityInterventionConfig = this.param;
        List<ImSecurityConfigParam> listLJIIL = null;
        if (imSecurityInterventionConfig != null) {
            strLJIIIIZZ = imSecurityInterventionConfig.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        ImSecurityInterventionConfig imSecurityInterventionConfig2 = this.param;
        if (imSecurityInterventionConfig2 != null) {
            listLJIIL = imSecurityInterventionConfig2.LJIIL();
        }
        Spannable spannableTextAddParams = textAddParams(strLJIIIIZZ, listLJIIL);
        if (duxTextView != null) {
            C1707880uR5.LIZJ(duxTextView);
            ImSecurityInterventionConfig imSecurityInterventionConfig3 = this.param;
            int i2 = 0;
            if (imSecurityInterventionConfig3 != null) {
                zAreEqual = Intrinsics.areEqual(imSecurityInterventionConfig3.LJIIIZ(), Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            if (zAreEqual) {
                i = 8388611;
            } else {
                i = 1;
            }
            duxTextView.setGravity(i);
            if (duxTextView.getMovementMethod() == null) {
                duxTextView.setMovementMethod(LinkMovementMethod.getInstance());
            }
            duxTextView.setHighlightColor(0);
            duxTextView.setText(spannableTextAddParams);
            ImSecurityInterventionConfig imSecurityInterventionConfig4 = this.param;
            if (imSecurityInterventionConfig4 == null || (strLJIIIIZZ2 = imSecurityInterventionConfig4.LJIIIIZZ()) == null || strLJIIIIZZ2.length() == 0) {
                i2 = 8;
            }
            duxTextView.setVisibility(i2);
        }
    }

    private final void initDescView(View view) {
        ViewGroup viewGroup;
        DuxTextView duxTextView;
        ViewGroup viewGroup2;
        this.descView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fw7);
        this.audioDelegate = new C1751510vZS(view);
        if (!TextUtils.isEmpty(this.audioPath)) {
            DuxTextView duxTextView2 = this.descView;
            if (duxTextView2 != null) {
                duxTextView2.setVisibility(8);
            }
            C1751510vZS c1751510vZS = this.audioDelegate;
            if (c1751510vZS != null && (viewGroup2 = c1751510vZS.LIZIZ) != null) {
                viewGroup2.setVisibility(0);
            }
            C1751510vZS c1751510vZS2 = this.audioDelegate;
            if (c1751510vZS2 != null) {
                ImSecurityInterventionConfig imSecurityInterventionConfig = this.param;
                String str = this.audioPath;
                c1751510vZS2.LIZIZ(false);
                ExView exView = c1751510vZS2.LIZLLL;
                if (exView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(exView, new ACListenerS14S1200000_34(c1751510vZS2, str, imSecurityInterventionConfig, 2));
                }
            }
            C1751510vZS c1751510vZS3 = this.audioDelegate;
            if (c1751510vZS3 != null) {
                duxTextView = c1751510vZS3.LJFF;
            } else {
                duxTextView = null;
            }
            initContentView(duxTextView);
            return;
        }
        C1751510vZS c1751510vZS4 = this.audioDelegate;
        if (c1751510vZS4 != null && (viewGroup = c1751510vZS4.LIZIZ) != null) {
            viewGroup.setVisibility(8);
        }
        initContentView(this.descView);
    }

    private final void initTitleView(View view) {
        int i;
        String string;
        List<ImSecurityConfigParam> listLJIIL;
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vz6);
        this.titleView = duxTextView;
        if (duxTextView != null) {
            C1707880uR5.LIZJ(duxTextView);
        }
        DuxTextView duxTextView2 = this.titleView;
        if (duxTextView2 != null) {
            ImSecurityInterventionConfig imSecurityInterventionConfig = this.param;
            if (imSecurityInterventionConfig == null || (string = imSecurityInterventionConfig.LJIILIIL()) == null) {
                string = getString(R.string.__res_0x7f11491f);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            ImSecurityInterventionConfig imSecurityInterventionConfig2 = this.param;
            if (imSecurityInterventionConfig2 != null) {
                listLJIIL = imSecurityInterventionConfig2.LJIIL();
            } else {
                listLJIIL = null;
            }
            Spannable spannableTextAddParams = textAddParams(string, listLJIIL);
            if (duxTextView2.getMovementMethod() == null) {
                duxTextView2.setMovementMethod(LinkMovementMethod.getInstance());
            }
            duxTextView2.setHighlightColor(0);
            duxTextView2.setText(spannableTextAddParams);
        }
        DuxTextView duxTextView3 = this.titleView;
        if (duxTextView3 != null) {
            ImSecurityInterventionConfig imSecurityInterventionConfig3 = this.param;
            if (imSecurityInterventionConfig3 != null && Intrinsics.areEqual(imSecurityInterventionConfig3.LJ(), Boolean.TRUE)) {
                i = 1;
            } else {
                i = 8388611;
            }
            duxTextView3.setGravity(i);
        }
    }

    public final String getMobLinkType(ImSecurityConfigParam paramConfig) {
        String strLIZ;
        String strLJ;
        Intrinsics.checkNotNullParameter(paramConfig, "paramConfig");
        String strLIZ2 = paramConfig.LIZ();
        boolean z = true;
        if ((strLIZ2 != null && StringsKt__StringsKt.indexOf$default((CharSequence) strLIZ2, "user/profile", 0, false, 6, (Object) null) == -1) || (strLIZ = paramConfig.LIZ()) == null || StringsKt__StringsKt.indexOf$default((CharSequence) strLIZ, "open_block", 0, false, 6, (Object) null) != -1) {
            String strLIZ3 = paramConfig.LIZ();
            if (strLIZ3 == null || StringsKt__StringsKt.indexOf$default((CharSequence) strLIZ3, "system/phone", 0, false, 6, (Object) null) != -1) {
                z = false;
            }
            if (!z || !IMExtensionsKt.isNonNullOrEmpty(paramConfig.LIZIZ()) || (strLJ = C194978119x.LJ(paramConfig.LIZIZ())) == null) {
                return "";
            }
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = strLJ.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return lowerCase;
        }
        return "homepage";
    }

    private final void initTopImageView(View view) {
        String strLJFF;
        ImSecurityInterventionConfig imSecurityInterventionConfig;
        int i;
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0yq_res_0x7f0aaf5d);
        this.topImgView = simpleDraweeView;
        if (simpleDraweeView != null) {
            simpleDraweeView.setMaxWidth(UIUtils.getScreenWidth(view.getContext()));
        }
        SimpleDraweeView simpleDraweeView2 = this.topImgView;
        if (simpleDraweeView2 != null) {
            simpleDraweeView2.setMaxHeight(UIUtils.getScreenHeight(view.getContext()));
        }
        SimpleDraweeView simpleDraweeView3 = this.topImgView;
        if (simpleDraweeView3 != null) {
            ImSecurityInterventionConfig imSecurityInterventionConfig2 = this.param;
            if (imSecurityInterventionConfig2 != null && Intrinsics.areEqual(imSecurityInterventionConfig2.LJ(), Boolean.TRUE)) {
                i = 0;
            } else {
                i = 8;
            }
            simpleDraweeView3.setVisibility(i);
        }
        ImSecurityInterventionConfig imSecurityInterventionConfig3 = this.param;
        String strLJFF2 = null;
        if (imSecurityInterventionConfig3 != null && (strLJFF = imSecurityInterventionConfig3.LJFF()) != null && strLJFF.length() != 0 && (imSecurityInterventionConfig = this.param) != null && Intrinsics.areEqual(imSecurityInterventionConfig.LJ(), Boolean.TRUE)) {
            SimpleDraweeView simpleDraweeView4 = this.topImgView;
            if (simpleDraweeView4 != null) {
                ImSecurityInterventionConfig imSecurityInterventionConfig4 = this.param;
                if (imSecurityInterventionConfig4 != null) {
                    strLJFF2 = imSecurityInterventionConfig4.LJFF();
                }
                simpleDraweeView4.setImageURI(Uri.parse(strLJFF2));
                return;
            }
            return;
        }
        SimpleDraweeView simpleDraweeView5 = this.topImgView;
        if (simpleDraweeView5 == null) {
            return;
        }
        simpleDraweeView5.setImageResource(R.drawable.im_img_dialog_minorprotection);
    }

    public final void setLayoutMarinTop(View view, int i) {
        LinearLayout.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (view != null) {
            layoutParams2 = view.getLayoutParams();
        }
        if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.topMargin = view.getContext().getResources().getDimensionPixelOffset(i);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }

    private final Spannable textAddParams(String str, List<ImSecurityConfigParam> list) {
        String strLIZIZ;
        String key;
        String strReplace$default = str;
        if (strReplace$default == null) {
            strReplace$default = "";
        }
        if (list != null) {
            for (ImSecurityConfigParam imSecurityConfigParam : list) {
                if (imSecurityConfigParam != null && (key = imSecurityConfigParam.getKey()) != null) {
                    String strLIZIZ2 = imSecurityConfigParam.LIZIZ();
                    if (strLIZIZ2 == null) {
                        strLIZIZ2 = "";
                    }
                    strReplace$default = StringsKt__StringsJVMKt.replace$default(strReplace$default, key, strLIZIZ2, false, 4, (Object) null);
                }
            }
        }
        Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(strReplace$default);
        if (list != null) {
            final int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55");
            for (final ImSecurityConfigParam imSecurityConfigParam2 : list) {
                if (imSecurityConfigParam2 != null && (strLIZIZ = imSecurityConfigParam2.LIZIZ()) != null) {
                    for (int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strReplace$default, strLIZIZ, 0, false, 4, (Object) null); iIndexOf$default != -1; iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strReplace$default, strLIZIZ, iIndexOf$default + strLIZIZ.length(), false, 4, (Object) null)) {
                        final String str2 = this.extra;
                        getContext();
                        spannableNewSpannable.setSpan(new ClickableSpan(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, this, imSecurityConfigParam2, str2) { // from class: X.15Jw
                            public final int a;
                            public final ImSecuritySkyEyeDialog b;
                            public final ImSecurityConfigParam c;
                            public final String d;

                            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                            public final void updateDrawState(TextPaint ds) {
                                Intrinsics.checkNotNullParameter(ds, "ds");
                                super.updateDrawState(ds);
                                ds.setColor(this.a);
                                ds.setUnderlineText(false);
                            }

                            @Override // android.text.style.ClickableSpan
                            public final void onClick(View widget) throws JSONException {
                                ImSecurityConfigParam imSecurityConfigParam3;
                                String strLIZ;
                                String str3;
                                Intrinsics.checkNotNullParameter(widget, "widget");
                                if (!C1373505Ja.LIZIZ(widget, 1200) && (imSecurityConfigParam3 = this.c) != null && (strLIZ = imSecurityConfigParam3.LIZ()) != null) {
                                    C1726060uuP.LIZIZ(strLIZ, "sky_eye");
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("toast_id", this.b.getToastId());
                                    jSONObject.put("window_type", this.b.getMobWindowType());
                                    if (this.b.isGroupChat()) {
                                        str3 = "group";
                                    } else {
                                        str3 = "private";
                                    }
                                    jSONObject.put("chat_type", str3);
                                    jSONObject.put("conversation_id", this.b.getConversationId());
                                    jSONObject.put("action_type", "click_link");
                                    jSONObject.put("link_type", this.b.getMobLinkType(this.c));
                                    jSONObject.put("skyeye_extra", this.d);
                                    C1866710yZG.LJI("im_warning_window", jSONObject);
                                }
                            }

                            {
                                Intrinsics.checkNotNullParameter(this, "dialog");
                                this.a = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                                this.b = this;
                                this.c = imSecurityConfigParam2;
                                this.d = str2;
                            }
                        }, iIndexOf$default, strLIZIZ.length() + iIndexOf$default, 33);
                    }
                }
            }
        }
        Intrinsics.checkNotNull(spannableNewSpannable);
        return spannableNewSpannable;
    }

    @Override // com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.ImBaseSecuritySkyEyeDialog, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws JSONException {
        ImSecurityInterventionConfig imSecurityInterventionConfig;
        int i;
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if ((bundle == null || (imSecurityInterventionConfig = (ImSecurityInterventionConfig) bundle.getParcelable("param")) == null) && (imSecurityInterventionConfig = this.param) == null) {
            dismiss();
            return;
        }
        this.param = imSecurityInterventionConfig;
        if (bundle != null) {
            i = bundle.getInt("level", this.level);
        } else {
            i = this.level;
        }
        this.level = i;
        initTopImageView(view);
        initTitleView(view);
        initDescView(view);
        adjustViewMargin(view);
        initCheckBoxView(view);
        initCloseView(view);
        this.actionButton1 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s__res_0x7f0a0363);
        this.actionButton2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s_);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("toast_id", getToastId());
        jSONObject.put("window_type", getMobWindowType());
        if (this.isGroupChat) {
            str = "group";
        } else {
            str = "private";
        }
        jSONObject.put("chat_type", str);
        jSONObject.put("conversation_id", this.conversationId);
        jSONObject.put("action_type", "show");
        jSONObject.put("skyeye_extra", this.extra);
        C1866710yZG.LJI("im_warning_window", jSONObject);
    }

    public ImSecuritySkyEyeDialog(int i, int i2, ImSecurityInterventionConfig imSecurityInterventionConfig, Bundle bundle) {
        int iIntValue;
        String string;
        Integer numLJI;
        this();
        this.param = imSecurityInterventionConfig;
        this.level = i;
        this.lastDialogId = i2;
        if (imSecurityInterventionConfig != null && (numLJI = imSecurityInterventionConfig.LJI()) != null) {
            iIntValue = numLJI.intValue();
        } else {
            iIntValue = -1;
        }
        this.curId = iIntValue;
        this.isGroupChat = bundle != null ? bundle.getBoolean("sky_eye_info_is_group", false) : false;
        this.conversationId = bundle != null ? bundle.getLong("conversation_id_key", 0L) : 0L;
        if (bundle != null) {
            string = bundle.getString("sky_eye_audio_path_key");
        } else {
            string = null;
        }
        this.audioPath = string;
        this.extra = bundle != null ? bundle.getString("sky_eye_extra") : null;
        setStyle(1, R.style.__res_0x7f12089a);
    }
}
