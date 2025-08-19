package com.ss.android.ugc.aweme.shortvideo;

import O.O;
import X.AbstractC770040U2l;
import X.C05U6;
import X.C0GHI;
import X.C0R63;
import X.C0TI7;
import X.C0TYL;
import X.C1365670lX8;
import X.C1G59;
import X.C2311141FRt;
import X.C2317371Fga;
import X.C676810QZw;
import X.C746350T9i;
import X.C757540Tgr;
import X.C758780Tir;
import X.C758820Tiv;
import X.C763440TqN;
import X.C763450TqO;
import X.C763460TqP;
import X.C770030U2k;
import X.InterfaceC759520Tk3;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS55S0100000_18;
import Y.AObjectS498S0100000_18;
import Y.AObjectS61S1100000_18;
import android.content.Context;
import android.content.Intent;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.property.FixCameraPerformanceStatistic;
import com.ss.android.ugc.aweme.shortvideo.TitleModule;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.expand.TitleMobUtils;
import com.ss.android.ugc.aweme.shortvideo.experiment.HashTagCountLimitLevelExperiment;
import com.ss.android.ugc.aweme.shortvideo.mob.HashTagMobHelper;
import com.ss.android.ugc.aweme.shortvideo.publish.TitleSensitivityChecker;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.view.HashTagMentionEditText;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class TitleModule {
    public final Fragment LIZ;
    public final HashTagMentionEditText LIZIZ;
    public final View LIZJ;
    public final View LIZLLL;
    public final AbstractC770040U2l LJFF;
    public final HashTagMobHelper LJI;
    public String LJII;
    public boolean LJIIIIZZ;
    public final int LJIIIZ;
    public final String LJIIJ;
    public TitleSensitivityChecker LJIIJJI;
    public final boolean LJIIL;
    public EditReportModel LJIILIIL;
    public VideoPublishEditModel LJIILJJIL;
    public C758820Tiv LJIILL;
    public String LJ = "";
    public final ArrayList<C0TI7> LJIILLIIL = new ArrayList<>();
    public BeforeOnClickListener LJIIZILJ = null;

    public interface BeforeOnClickListener {

        public enum ViewType {
            MENTION,
            HASHTAG
        }

        boolean LIZ(ViewType viewType);
    }

    public final List<TextExtraStruct> LJFF() {
        return this.LIZIZ.getTextExtraStructListWithHashTag();
    }

    public final void LJIJ() {
        this.LIZIZ.LJIIIZ();
    }

    public final String LJI() {
        return this.LIZIZ.getActualText().toString();
    }

    public final void LJIIJ() {
        C758820Tiv c758820Tiv = this.LJIILL;
        if (!((ArrayList) c758820Tiv.LIZ).isEmpty() && c758820Tiv.LIZJ) {
            c758820Tiv.LIZJ = false;
            c758820Tiv.LIZIZ = null;
            ((ArrayList) c758820Tiv.LIZ).clear();
        }
    }

    public final String LJ() {
        List<TextExtraStruct> listLJFF = LJFF();
        StringBuilder sb = new StringBuilder("");
        if (!C676810QZw.LIZ(listLJFF)) {
            for (int i = 0; i < listLJFF.size(); i++) {
                TextExtraStruct textExtraStruct = listLJFF.get(i);
                if (i == 0) {
                    sb.append(textExtraStruct.getHashTagName());
                } else {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb.append(textExtraStruct.getHashTagName());
                }
            }
        }
        return sb.toString();
    }

    public final void LJIIIIZZ() {
        boolean z;
        int selectionStart;
        Editable text = this.LIZIZ.getText();
        String str = this.LJ;
        EditReportModel editReportModel = this.LJIILIIL;
        if (text != null && text.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        TitleMobUtils.LIZ(editReportModel, str, z);
        if (this.LIZIZ.getSelectionEnd() > this.LIZIZ.getSelectionStart()) {
            return;
        }
        BeforeOnClickListener beforeOnClickListener = this.LJIIZILJ;
        if (beforeOnClickListener != null && beforeOnClickListener.LIZ(BeforeOnClickListener.ViewType.HASHTAG)) {
            return;
        }
        if (HashTagCountLimitLevelExperiment.LIZJ()) {
            HashTagCountLimitLevelExperiment.LJFF(this.LIZIZ.getContext(), this.LJIILIIL, this.LJ);
            return;
        }
        if (text == null || text.length() > this.LJIIIZ || (selectionStart = Selection.getSelectionStart(text)) == -1) {
            return;
        }
        if (this.LJFF != null && !text.toString().endsWith("#")) {
            AbstractC770040U2l abstractC770040U2l = this.LJFF;
            String string = text.toString();
            abstractC770040U2l.getClass();
            Intrinsics.checkNotNullParameter(string, "<set-?>");
            abstractC770040U2l.c = string;
        }
        HashTagMobHelper hashTagMobHelper = this.LJI;
        if (hashTagMobHelper != null) {
            hashTagMobHelper.gl1("click_tag_button");
        }
        text.insert(selectionStart, "#");
        this.LIZIZ.requestFocus();
        C1365670lX8.LIZJ(this.LIZ.requireActivity(), this.LIZIZ);
    }

    public final void LJIIIZ() {
        boolean z;
        String string;
        Editable text = this.LIZIZ.getText();
        String str = this.LJ;
        EditReportModel editReportModel = this.LJIILIIL;
        if (text != null && text.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        TitleMobUtils.LIZIZ(editReportModel, str, z);
        if (this.LIZIZ.getSelectionEnd() > this.LIZIZ.getSelectionStart()) {
            return;
        }
        if (CreativeLoginDSLKt.LJIIIIZZ()) {
            CreativeLoginDSLKt.LIZ(new AObjectS61S1100000_18(this, this.LIZ.getString(R.string.__res_0x7f116b69), 1));
            return;
        }
        BeforeOnClickListener beforeOnClickListener = this.LJIIZILJ;
        if (beforeOnClickListener != null && beforeOnClickListener.LIZ(BeforeOnClickListener.ViewType.MENTION)) {
            return;
        }
        HashTagMentionEditText hashTagMentionEditText = this.LIZIZ;
        C1365670lX8.LIZJ(hashTagMentionEditText.getContext(), hashTagMentionEditText);
        if (text != null && text.length() <= this.LJIIIZ) {
            int selectionStart = Selection.getSelectionStart(text);
            if (selectionStart == -1) {
                return;
            }
            AbstractC770040U2l abstractC770040U2l = this.LJFF;
            if (abstractC770040U2l != null) {
                String string2 = text.toString();
                Intrinsics.checkNotNullParameter(string2, "<set-?>");
                abstractC770040U2l.c = string2;
            }
            text.insert(selectionStart, "@");
            return;
        }
        Context context = this.LIZLLL.getContext();
        if (this.LJIIJ.isEmpty()) {
            string = context.getString(R.string.__res_0x7f117ac2, Integer.valueOf(this.LJIIIZ));
        } else {
            string = this.LJIIJ;
        }
        CreativeStyleToastFactory.LIZJ(context, string);
    }

    public final void LJIIZILJ() {
        int i;
        final C758820Tiv c758820Tiv = new C758820Tiv();
        this.LJIILL = c758820Tiv;
        HashTagMentionEditText hashTagMentionEditText = this.LIZIZ;
        if (hashTagMentionEditText != null) {
            hashTagMentionEditText.addTextChangedListener(new TextWatcher() { // from class: X.0Tip
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    C758820Tiv c758820Tiv2 = c758820Tiv;
                    String string = editable.toString();
                    c758820Tiv2.getClass();
                    if (TextUtils.isEmpty(string)) {
                        c758820Tiv2.LIZJ = true;
                        return;
                    }
                    if (!c758820Tiv2.LIZJ) {
                        return;
                    }
                    if (TextUtils.isEmpty(c758820Tiv2.LIZIZ)) {
                        ((ArrayList) c758820Tiv2.LIZ).add(string);
                        c758820Tiv2.LIZIZ = string;
                        return;
                    }
                    int length = c758820Tiv2.LIZIZ.length();
                    int length2 = string.length();
                    if (length == length2) {
                        return;
                    }
                    if (length > length2) {
                        c758820Tiv2.LIZJ = false;
                        c758820Tiv2.LIZIZ = null;
                        ((ArrayList) c758820Tiv2.LIZ).clear();
                    } else if (!string.startsWith(c758820Tiv2.LIZIZ)) {
                        c758820Tiv2.LIZJ = false;
                        c758820Tiv2.LIZIZ = null;
                        ((ArrayList) c758820Tiv2.LIZ).clear();
                    } else {
                        ((ArrayList) c758820Tiv2.LIZ).add(string.substring(length));
                        c758820Tiv2.LIZIZ = string;
                    }
                }
            });
        }
        if (this.LIZJ != null) {
            if (C2317371Fga.LJIJI.isChildrenMode()) {
                this.LIZJ.setVisibility(8);
            } else {
                this.LIZJ.setVisibility(0);
            }
        }
        HashTagMentionEditText hashTagMentionEditText2 = this.LIZIZ;
        Context context = hashTagMentionEditText2.getContext();
        if (C2317371Fga.LJIJI.isChildrenMode()) {
            i = R.color.__res_0x7f0616ee;
        } else {
            i = R.color.__res_0x7f0601f2;
        }
        hashTagMentionEditText2.setMentionTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
        if (this.LIZJ != null && !C2317371Fga.LJIJI.isChildrenMode()) {
            C05U6.LIZ(this.LIZJ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZJ, new ACListenerS40S0100000_2(this, 3879));
        }
        View view = this.LIZLLL;
        if (view != null) {
            C05U6.LIZ(view);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZLLL, new ACListenerS55S0100000_18(this, 11));
        }
        if (this.LJIIIIZZ) {
            this.LIZIZ.setFixLengthInFront(this.LJII.length());
        }
        this.LIZIZ.addTextChangedListener(new TextWatcher() { // from class: X.0Tim
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                TitleModule titleModule = this.a;
                for (int i2 = 0; i2 < titleModule.LJIILLIIL.size(); i2++) {
                    titleModule.LJIILLIIL.get(i2).yT(titleModule);
                }
                Editable text = this.a.LIZIZ.getText();
                if (text.length() > this.a.LJIIIZ) {
                    int selectionEnd = Selection.getSelectionEnd(text);
                    this.a.LIZIZ.setText(text.toString().substring(0, this.a.LJIIIZ));
                    Editable text2 = this.a.LIZIZ.getText();
                    if (selectionEnd > text2.length()) {
                        selectionEnd = text2.length();
                    }
                    Selection.setSelection(text2, selectionEnd);
                    if (this.a.LJIIJ.isEmpty()) {
                        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b8d5, this.a.LIZ.getContext());
                    } else {
                        CreativeStyleToastFactory.LIZJ(this.a.LIZ.getContext(), this.a.LJIIJ);
                    }
                }
            }
        });
        this.LIZIZ.LIZIZ(new InterfaceC759520Tk3() { // from class: X.0Tj1
            @Override // X.InterfaceC759520Tk3
            public final void LIZ() {
                this.LIZ.getClass();
            }
        });
        if (FixCameraPerformanceStatistic.LIZ()) {
            this.LIZIZ.addTextChangedListener(C2311141FRt.LIZLLL("publish_title_text", "text-changed", "after-text-changed", new AObjectS498S0100000_18(this, 9), null));
        }
    }

    public final void LJIILLIIL(int i) {
        HashTagMentionEditText hashTagMentionEditText = this.LIZIZ;
        if (hashTagMentionEditText != null) {
            hashTagMentionEditText.setVideoType(i);
        }
    }

    public final boolean LIZLLL(User user) {
        return C763450TqO.LIZ(this.LIZIZ, new C763460TqP(0, user.getNickname(), user.getUid(), user.getSecUid(), user.getFollowStatus()));
    }

    public final void LJIIJJI(Intent intent) {
        User user;
        C2317371Fga.LJFF.getClass();
        if (intent != null && (user = (User) intent.getSerializableExtra("extra_data")) != null) {
            C763450TqO.LIZ(this.LIZIZ, new C763460TqP(0, user.getNickname(), user.getUid(), user.getSecUid(), user.getFollowStatus()));
        }
        this.LIZIZ.LJIIL();
    }

    public final void LIZ(List<AVChallenge> list) {
        if (!CollectionUtils.isEmpty(list)) {
            ((HashMap) this.LIZIZ.f12635t).clear();
            for (AVChallenge aVChallenge : list) {
                if (aVChallenge != null) {
                    String string = this.LIZIZ.getText().toString();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("#");
                    sb.append(aVChallenge.getChallengeName());
                    sb.append(" ");
                    if (!string.contains(StringBuilderCache.release(sb))) {
                        LIZIZ(aVChallenge);
                    }
                }
            }
        }
    }

    public final void LIZIZ(AVChallenge aVChallenge) {
        HashTagMentionEditText hashTagMentionEditText = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#");
        sb.append(aVChallenge.getChallengeName());
        hashTagMentionEditText.LIZJ(aVChallenge, StringBuilderCache.release(sb));
        C757540Tgr c757540TgrLIZ = C0TYL.LIZ(this.LIZIZ.getText().toString(), aVChallenge.getChallengeName());
        if (c757540TgrLIZ.LIZIZ <= this.LJIIIZ) {
            this.LIZIZ.getText().insert(c757540TgrLIZ.LIZ, c757540TgrLIZ.LIZJ);
        }
        this.LIZIZ.LJIIZILJ(true);
    }

    public final void LJIIL(User user) {
        int iLastIndexOf;
        if (user != null) {
            Editable text = this.LIZIZ.getText();
            int selectionStart = this.LIZIZ.getSelectionStart();
            if (text != null && (iLastIndexOf = text.toString().lastIndexOf("@")) >= 0 && selectionStart > iLastIndexOf) {
                text.delete(iLastIndexOf, selectionStart);
            }
            C763450TqO.LIZ(this.LIZIZ, new C763460TqP(0, user.getNickname(), user.getUid(), user.getSecUid(), user.getFollowStatus()));
        }
        this.LIZIZ.LJIIL();
    }

    public final void LJIILJJIL(List<TextExtraStruct> list) {
        this.LIZIZ.setAVTextExtraList(list);
        if (!Lists.isEmpty(list)) {
            for (TextExtraStruct textExtraStruct : list) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("#");
                sb.append(textExtraStruct.getHashTagName());
                String strTrim = StringBuilderCache.release(sb).trim();
                if (!C763440TqN.LIZ(strTrim)) {
                    this.LIZIZ.LIZJ(C758780Tir.LIZ(textExtraStruct), strTrim);
                }
            }
        }
    }

    public final void LJIILIIL(String str, String str2) {
        HashTagMentionEditText hashTagMentionEditText = this.LIZIZ;
        Boolean boolValueOf = Boolean.valueOf(this.LJIIL);
        Intrinsics.checkNotNullParameter(hashTagMentionEditText, "<this>");
        C763450TqO.LIZIZ(hashTagMentionEditText, str, str2, boolValueOf, hashTagMentionEditText.getSelectionStart(), true);
    }

    public final TitleSensitivityChecker LJII(int i, boolean z) {
        TitleSensitivityChecker titleSensitivityChecker = null;
        if (z || i == 2 || i == 1 || (this.LIZIZ.getText() != null && this.LIZIZ.getText().toString().isEmpty())) {
            return null;
        }
        if (this.LJIIJJI == null) {
            if (SettingsManager.getInstance().getBooleanValue("allowed_post_prompts", false)) {
                titleSensitivityChecker = new TitleSensitivityChecker();
            }
            this.LJIIJJI = titleSensitivityChecker;
        }
        return this.LJIIJJI;
    }

    public final void LIZJ(String str, String str2, String str3) {
        HashTagMentionEditText hashTagMentionEditText = this.LIZIZ;
        if (hashTagMentionEditText != null && hashTagMentionEditText.LJI(str2)) {
            return;
        }
        C763450TqO.LIZ(this.LIZIZ, new C763460TqP(0, str, str2, str3, 0));
    }

    public final void LJIILL(String str, String str2, boolean z) {
        if (!TextUtils.isEmpty(str)) {
            this.LIZIZ.setText(str);
            try {
                this.LIZIZ.setSelection(str.length());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.tit7", "setitandcha6", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJI(C0GHI.LIZIZ, O.C("set title error:", str));
            }
            this.LJII = str2;
            this.LJIIIIZZ = z;
        }
    }

    public TitleModule(Fragment fragment, HashTagMentionEditText hashTagMentionEditText, View view, View view2, boolean z) {
        this.LIZ = fragment;
        this.LIZIZ = hashTagMentionEditText;
        this.LIZJ = view;
        this.LIZLLL = view2;
        this.LJIIL = z;
        Pair<Integer, String> pairLIZ = C746350T9i.LIZ(z);
        this.LJIIIZ = pairLIZ.getFirst().intValue();
        this.LJIIJ = pairLIZ.getSecond();
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            this.LJFF = (AbstractC770040U2l) C0R63.LIZIZ(fragment, activity, null).get(C770030U2k.class);
            this.LJI = (HashTagMobHelper) C0R63.LIZIZ(fragment, activity, null).get(HashTagMobHelper.class);
        }
    }
}
