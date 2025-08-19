package com.ss.android.ugc.aweme.profile.ui;

import X.AnonymousClass0130;
import X.C054M;
import X.C054N;
import X.C0L5Q;
import X.C1065680djH;
import X.C10RI;
import X.C1214150hak;
import X.C1329300kaT;
import X.C1396490mKq;
import X.C1HFP;
import X.C1HFQ;
import X.C1HFR;
import X.C1HFS;
import X.C1HFT;
import X.C221700ma;
import X.C541710L6g;
import X.C715910Rvu;
import X.InterfaceC192359107e;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.MovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.titlebar.ButtonTitleBar;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.presenter.UserPresenter;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragmentNew;
import com.ss.android.ugc.aweme.profile.util.ProfileDynamicTextHelper;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.views.mention.MentionEditText;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class ProfileEditSignatureFragmentNew extends ProfileEditSignatureFragment {
    public static final C0L5Q Companion = new C0L5Q();
    public static String atEnterMethod = "";
    public static String topicEnterMethod = "";
    public boolean hasTriggerChangeSignature;
    public ViewStub mChallengeViewStub;
    public ViewStub mExpandViewStub;
    public C1HFT mExpandWidget;
    public ConstraintLayout mLayoutContainer;
    public ViewStub mMentionViewStub;
    public C1065680djH mPanelManager;
    public View mRelationTagsContainer;
    public ViewStub mRelationTagsViewStub;
    public List<TextExtraStruct> mSavedTextStructList;
    public ScrollView mScrollView;
    public ViewStub mShareSignatureViewStub;
    public InterfaceC192359107e mUpdateListener;
    public View svSpareArea;
    public final ConstraintSet mConstraintSet = new ConstraintSet();
    public C1HFR mWidgetManager = new Object() { // from class: X.1HFR
    };
    public final int mMaxLength = C221700ma.LIZ;
    public final int mMaxLines = AnonymousClass0130.LIZ;
    public final List<TextExtraStruct> mOriginTextStructList = new ArrayList();
    public final C1HFP mKeyboardDetector = new C1HFP();

    public final C1HFT getMExpandWidget() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragment, com.ss.android.ugc.aweme.profile.ui.ProfileEditInputFragment, com.ss.android.ugc.aweme.profile.ui.ProfileDetailEditFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/ui/ProfileEditSignatureFragmentNew";
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragment, com.ss.android.ugc.aweme.profile.ui.ProfileEditInputFragment, com.ss.android.ugc.aweme.profile.ui.ProfileDetailEditFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ProfileEditSignatureFragmentNew";
    }

    public final void setMExpandWidget(C1HFT c1hft) {
    }

    public final boolean getHasTriggerChangeSignature() {
        return this.hasTriggerChangeSignature;
    }

    public final ConstraintSet getMConstraintSet() {
        return this.mConstraintSet;
    }

    public final C1HFP getMKeyboardDetector() {
        return this.mKeyboardDetector;
    }

    public final int getMMaxLength() {
        return this.mMaxLength;
    }

    public final int getMMaxLines() {
        return this.mMaxLines;
    }

    public final List<TextExtraStruct> getMOriginTextStructList() {
        return this.mOriginTextStructList;
    }

    public final C1065680djH getMPanelManager() {
        return this.mPanelManager;
    }

    public final View getMRelationTagsContainer() {
        return this.mRelationTagsContainer;
    }

    public final List<TextExtraStruct> getMSavedTextStructList() {
        return this.mSavedTextStructList;
    }

    public final InterfaceC192359107e getMUpdateListener() {
        return this.mUpdateListener;
    }

    public final C1HFR getMWidgetManager() {
        return this.mWidgetManager;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragment, com.ss.android.ugc.aweme.profile.ui.ProfileEditInputFragment
    public boolean onBackPressed() {
        DmtEditText dmtEditText = this.mSignatureInput;
        if (dmtEditText != null) {
            KeyboardUtils.dismissKeyboard(dmtEditText);
        }
        return super.onBackPressed();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        DmtEditText dmtEditText = this.mSignatureInput;
        if (dmtEditText != null) {
            KeyboardUtils.dismissKeyboard(dmtEditText);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragment
    public void initSaveBtnView() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mTitleBar.getEndBtn(), new ACListenerS40S0100000_2(this, 3560));
        disableSaveButton();
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragment
    public void toShareSignature() {
        Pair<String, ArrayList<TextExtraStruct>> pairProcessSignature = processSignature();
        C1329300kaT.LIZIZ(getActivity(), pairProcessSignature.getFirst(), pairProcessSignature.getSecond(), 1);
    }

    public final void bindKeyboard() {
        DmtEditText dmtEditText = this.mSignatureInput;
        if (dmtEditText != null) {
            dmtEditText.addTextChangedListener(new TextWatcher() { // from class: X.1HFK
                public String a = "";
                public boolean b = true;
                public final ArrayList<TextExtraStruct> c = new ArrayList<>();

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    int lineCount;
                    int selectionStart;
                    int selectionEnd;
                    int length;
                    String strSubstring;
                    int length2;
                    MentionEditText mentionEditText;
                    MentionEditText mentionEditText2;
                    MentionEditText mentionEditText3;
                    DmtEditText dmtEditText2 = this.d.mSignatureInput;
                    int length3 = 0;
                    if (dmtEditText2 != null) {
                        lineCount = dmtEditText2.getLineCount();
                    } else {
                        lineCount = 0;
                    }
                    ArrayList<TextExtraStruct> textExtraStructList = null;
                    if (!this.b) {
                        int i = AnonymousClass0130.LIZ;
                        if (lineCount > AnonymousClass0130.LIZ) {
                            DmtToast.makeNeutralToast(this.d.getContext(), R.string.__res_0x7f116f8f, 0).show();
                        }
                        DmtEditText dmtEditText3 = this.d.mSignatureInput;
                        if (dmtEditText3 != null) {
                            dmtEditText3.removeTextChangedListener(this);
                        }
                        DmtEditText dmtEditText4 = this.d.mSignatureInput;
                        if (dmtEditText4 != null) {
                            dmtEditText4.setText(this.a);
                        }
                        ArrayList<TextExtraStruct> arrayList = this.c;
                        DmtEditText dmtEditText5 = this.d.mSignatureInput;
                        if ((dmtEditText5 instanceof MentionEditText) && (mentionEditText3 = (MentionEditText) dmtEditText5) != null) {
                            mentionEditText3.setTextExtraList(arrayList);
                        }
                        DmtEditText dmtEditText6 = this.d.mSignatureInput;
                        if (dmtEditText6 != null) {
                            dmtEditText6.addTextChangedListener(this);
                        }
                        DmtEditText dmtEditText7 = this.d.mSignatureInput;
                        if (dmtEditText7 != null) {
                            Editable text = dmtEditText7.getText();
                            if (text != null) {
                                length3 = text.length();
                            }
                            dmtEditText7.setSelection(length3);
                            return;
                        }
                        return;
                    }
                    int i2 = AnonymousClass0130.LIZ;
                    if (lineCount > AnonymousClass0130.LIZ) {
                        String strValueOf = String.valueOf(editable);
                        DmtEditText dmtEditText8 = this.d.mSignatureInput;
                        if (dmtEditText8 != null) {
                            selectionStart = dmtEditText8.getSelectionStart();
                        } else {
                            selectionStart = 0;
                        }
                        DmtEditText dmtEditText9 = this.d.mSignatureInput;
                        if (dmtEditText9 != null) {
                            selectionEnd = dmtEditText9.getSelectionEnd();
                        } else {
                            selectionEnd = 0;
                        }
                        if (selectionStart == selectionEnd && selectionStart < strValueOf.length() && selectionStart >= 1) {
                            StringBuilder sb = StringBuilderCache.get();
                            String strSubstring2 = strValueOf.substring(0, selectionStart - 1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                            sb.append(strSubstring2);
                            String strSubstring3 = strValueOf.substring(selectionStart);
                            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                            sb.append(strSubstring3);
                            strSubstring = StringBuilderCache.release(sb);
                        } else {
                            if (editable != null) {
                                length = editable.length();
                            } else {
                                length = 0;
                            }
                            strSubstring = strValueOf.substring(0, length - 1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        }
                        DmtEditText dmtEditText10 = this.d.mSignatureInput;
                        if ((dmtEditText10 instanceof MentionEditText) && (mentionEditText2 = (MentionEditText) dmtEditText10) != null && (textExtraStructList = mentionEditText2.getTextExtraStructList()) != null) {
                            ArrayList arrayList2 = new ArrayList();
                            Iterator<TextExtraStruct> it = textExtraStructList.iterator();
                            while (it.hasNext()) {
                                TextExtraStruct next = it.next();
                                TextExtraStruct textExtraStruct = next;
                                if (textExtraStruct.getStart() >= 0 && textExtraStruct.getEnd() < strSubstring.length()) {
                                    arrayList2.add(next);
                                }
                            }
                        }
                        DmtEditText dmtEditText11 = this.d.mSignatureInput;
                        if (dmtEditText11 != null) {
                            dmtEditText11.setText(strSubstring);
                        }
                        if (textExtraStructList != null) {
                            DmtEditText dmtEditText12 = this.d.mSignatureInput;
                            if ((dmtEditText12 instanceof MentionEditText) && (mentionEditText = (MentionEditText) dmtEditText12) != null) {
                                mentionEditText.setTextExtraList(textExtraStructList);
                            }
                        }
                        DmtEditText dmtEditText13 = this.d.mSignatureInput;
                        if (dmtEditText13 != null) {
                            Editable text2 = dmtEditText13.getText();
                            if (text2 != null) {
                                length2 = text2.length();
                            } else {
                                length2 = 0;
                            }
                            dmtEditText13.setSelection(length2);
                        }
                        DmtToast.makeNeutralToast(this.d.getContext(), R.string.__res_0x7f116f8f, 0).show();
                        return;
                    }
                    if (editable != null) {
                        editable.toString();
                    }
                }

                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    MentionEditText mentionEditText;
                    ArrayList<TextExtraStruct> textExtraStructList;
                    if (i2 == 0) {
                        this.a = String.valueOf(charSequence);
                        DmtEditText dmtEditText2 = this.d.mSignatureInput;
                        if ((dmtEditText2 instanceof MentionEditText) && (mentionEditText = (MentionEditText) dmtEditText2) != null && (textExtraStructList = mentionEditText.getTextExtraStructList()) != null) {
                            this.c.clear();
                            this.c.addAll(textExtraStructList);
                        }
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:30:0x0073  */
                @Override // android.text.TextWatcher
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onTextChanged(java.lang.CharSequence r6, int r7, int r8, int r9) {
                    /*
                        r5 = this;
                        com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragmentNew r2 = r5.d
                        com.bytedance.ies.dmt.ui.widget.DmtEditText r1 = r2.mSignatureInput
                        int r0 = X.C221700ma.LIZ
                        int r0 = X.C221700ma.LIZ
                        boolean r0 = r2.checkLength(r1, r0)
                        r3 = 0
                        if (r0 == 0) goto L12
                        r5.b = r3
                        return
                    L12:
                        com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragmentNew r1 = r5.d
                        com.bytedance.ies.dmt.ui.widget.DmtEditText r0 = r1.mSignatureInput
                        if (r0 == 0) goto L1b
                        r1.checkBlankLine(r0)
                    L1b:
                        com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragmentNew r4 = r5.d
                        com.bytedance.ies.dmt.ui.widget.DmtEditText r2 = r4.mSignatureInput
                        boolean r1 = r2 instanceof android.widget.EditText
                        r0 = 0
                        if (r1 == 0) goto L2a
                        if (r2 == 0) goto L2a
                        android.text.Editable r0 = r2.getText()
                    L2a:
                        java.lang.String r0 = java.lang.String.valueOf(r0)
                        r4.updateSaveBtnState(r0)
                        if (r8 != 0) goto L73
                        com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragmentNew r0 = r5.d
                        com.bytedance.ies.dmt.ui.widget.DmtEditText r0 = r0.mSignatureInput
                        if (r0 == 0) goto L71
                        int r1 = r0.getLineCount()
                    L3d:
                        int r0 = X.AnonymousClass0130.LIZ
                        int r0 = X.AnonymousClass0130.LIZ
                        if (r1 <= r0) goto L73
                        r0 = 0
                    L44:
                        r5.b = r0
                        if (r0 != 0) goto L75
                        java.util.ArrayList<com.ss.android.ugc.aweme.model.TextExtraStruct> r0 = r5.c
                        java.util.Iterator r2 = r0.iterator()
                    L4e:
                        boolean r0 = r2.hasNext()
                        if (r0 == 0) goto L75
                        java.lang.Object r1 = r2.next()
                        com.ss.android.ugc.aweme.model.TextExtraStruct r1 = (com.ss.android.ugc.aweme.model.TextExtraStruct) r1
                        int r0 = r1.getStart()
                        if (r0 <= r7) goto L4e
                        int r0 = r1.getStart()
                        int r0 = r0 - r9
                        r1.setStart(r0)
                        int r0 = r1.getEnd()
                        int r0 = r0 - r9
                        r1.setEnd(r0)
                        goto L4e
                    L71:
                        r1 = 0
                        goto L3d
                    L73:
                        r0 = 1
                        goto L44
                    L75:
                        com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragmentNew r1 = r5.d
                        com.bytedance.ies.dmt.ui.widget.DmtEditText r0 = r1.mSignatureInput
                        if (r0 == 0) goto L7f
                        int r3 = r0.length()
                    L7f:
                        r1.handleSignatureHint(r3)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1HFK.onTextChanged(java.lang.CharSequence, int, int, int):void");
                }
            });
        }
        final C1HFP c1hfp = this.mKeyboardDetector;
        c1hfp.getClass();
        final View view = getView();
        if (view != null) {
            final C1HFQ c1hfq = new C1HFQ();
            Rect rect = new Rect();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(view, rect);
            c1hfq.LIZ = rect.height();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1HFN
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    Rect rect2 = new Rect();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(view, rect2);
                    int iHeight = rect2.height();
                    C1HFQ c1hfq2 = c1hfq;
                    int i = c1hfq2.LIZ;
                    if (i == 0) {
                        c1hfq2.LIZ = iHeight;
                        return;
                    }
                    int i2 = i - iHeight;
                    if (i2 > 100) {
                        C1HFS c1hfs = c1hfp.LIZ;
                        if (c1hfs != null) {
                            c1hfs.onVisibilityChanged(true);
                        }
                        c1hfq.LIZ = iHeight;
                        return;
                    }
                    if (i2 >= -100) {
                        return;
                    }
                    C1HFS c1hfs2 = c1hfp.LIZ;
                    if (c1hfs2 != null) {
                        c1hfs2.onVisibilityChanged(false);
                    }
                    c1hfq.LIZ = iHeight;
                }
            });
        }
        this.mKeyboardDetector.LIZ = new C1HFS() { // from class: X.1HFO
            @Override // X.C1HFS
            public final void onVisibilityChanged(boolean z) {
                int length;
                if (z) {
                    this.LIZ.getMWidgetManager();
                    ProfileEditSignatureFragmentNew profileEditSignatureFragmentNew = this.LIZ;
                    DmtEditText dmtEditText2 = profileEditSignatureFragmentNew.mSignatureInput;
                    if (dmtEditText2 != null) {
                        length = dmtEditText2.length();
                    } else {
                        length = 0;
                    }
                    profileEditSignatureFragmentNew.handleSignatureHint(length);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragment, com.ss.android.ugc.aweme.profile.ui.ProfileEditInputFragment
    public void returnProfileInfo() throws JSONException {
        log("returnProfileInfo");
        C1329300kaT.LIZIZ = false;
        Pair<String, ArrayList<TextExtraStruct>> pairProcessSignature = processSignature();
        String first = pairProcessSignature.getFirst();
        ArrayList<TextExtraStruct> second = pairProcessSignature.getSecond();
        sendMentionMob(second);
        if (getActivity() instanceof EditSelfBriefActivity) {
            prepareChangeSignature(first, second, false);
            return;
        }
        closeKeyboardIfRefactor();
        InterfaceC192359107e interfaceC192359107e = this.mUpdateListener;
        if (interfaceC192359107e == null) {
            return;
        }
        interfaceC192359107e.LIZ(first, second);
    }

    private final void initLargeFontMode() {
        TextView textView;
        setTitleBarLargeFont();
        DmtEditText dmtEditText = this.mSignatureInput;
        if (dmtEditText != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            dmtEditText.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
        }
        TextView textView2 = this.mSignatureLengthHintV2;
        if (textView2 != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            textView2.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(12));
        }
        View view = this.mRelationTagsContainer;
        if (view != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vwv)) != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            textView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
        }
        TextView textView3 = this.mSignatureLengthHint;
        if (textView3 != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            textView3.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(12));
        }
    }

    public final Pair<String, ArrayList<TextExtraStruct>> processSignature() {
        String string;
        ArrayList<TextExtraStruct> arrayList;
        MentionEditText mentionEditText;
        int i;
        boolean z;
        Editable text;
        DmtEditText dmtEditText = this.mSignatureInput;
        if (dmtEditText == null || (text = dmtEditText.getText()) == null || (string = text.toString()) == null) {
            string = "";
        }
        int length = string.length() - 1;
        int i2 = 0;
        boolean z2 = false;
        while (i2 <= length) {
            if (!z2) {
                i = i2;
            } else {
                i = length;
            }
            if (Intrinsics.compare((int) string.charAt(i), 32) <= 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z2) {
                if (!z) {
                    z2 = true;
                } else {
                    i2++;
                }
            } else {
                if (!z) {
                    break;
                }
                length--;
            }
        }
        String string2 = string.subSequence(i2, length + 1).toString();
        ArrayList arrayList2 = new ArrayList();
        DmtEditText dmtEditText2 = this.mSignatureInput;
        if (!(dmtEditText2 instanceof MentionEditText) || (mentionEditText = (MentionEditText) dmtEditText2) == null || (arrayList = mentionEditText.getTextExtraStructList()) == null) {
            arrayList = new ArrayList<>();
        }
        arrayList2.addAll(arrayList);
        fixExtraStruct(string2, string, arrayList2);
        return new Pair<>(string2, arrayList2);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1HFL] */
    public final void initRelationTagContainer() {
        RecyclerView recyclerView;
        List<String> specialPeopleLabels;
        TextView textView;
        ViewStub viewStub = this.mRelationTagsViewStub;
        View viewInflate = null;
        if (viewStub != null) {
            viewInflate = viewStub.inflate();
        }
        this.mRelationTagsContainer = viewInflate;
        if (viewInflate != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.vwv)) != null) {
            textView.setText(ProfileDynamicTextHelper.LIZ(ProfileDynamicTextHelper.ProfileDynamicText.SIGNATURE_MENTION_GUIDE));
        }
        View view = this.mRelationTagsContainer;
        if (view != null && (recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wpr)) != null) {
            FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(getContext());
            flexboxLayoutManager.setFlexDirection(0);
            flexboxLayoutManager.setFlexWrap(1);
            recyclerView.setLayoutManager(flexboxLayoutManager);
            C054N c054n = new C054N(new C054M() { // from class: X.1HFL
                @Override // X.C054M
                public final void LIZ(String title) {
                    Editable text;
                    Intrinsics.checkNotNullParameter(title, "title");
                    ProfileEditSignatureFragmentNew profileEditSignatureFragmentNew = this.LIZ;
                    DmtEditText dmtEditText = profileEditSignatureFragmentNew.mSignatureInput;
                    if (dmtEditText != null) {
                        if (dmtEditText.getSelectionStart() <= 0 || ((text = dmtEditText.getText()) != null && text.charAt(dmtEditText.getSelectionStart() - 1) == '\n')) {
                            C1065680djH mPanelManager = profileEditSignatureFragmentNew.getMPanelManager();
                            if (mPanelManager != null) {
                                mPanelManager.LIZLLL(title);
                            }
                            if (profileEditSignatureFragmentNew.getMPanelManager() != null) {
                                C1065680djH.LIZIZ("label");
                            }
                            Editable text2 = dmtEditText.getText();
                            if (text2 != null) {
                                text2.insert(dmtEditText.getSelectionStart(), title + (char) 65306);
                            }
                        } else {
                            if (dmtEditText.getLineCount() < AnonymousClass0130.LIZ) {
                                C1065680djH mPanelManager2 = profileEditSignatureFragmentNew.getMPanelManager();
                                if (mPanelManager2 != null) {
                                    mPanelManager2.LIZLLL(title);
                                }
                                if (profileEditSignatureFragmentNew.getMPanelManager() != null) {
                                    C1065680djH.LIZIZ("label");
                                }
                            }
                            Editable text3 = dmtEditText.getText();
                            if (text3 != null) {
                                text3.insert(dmtEditText.getSelectionStart(), "\n" + title + (char) 65306);
                            }
                        }
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("label_name", title);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("click_profile_at_label", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragmentNew", "com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragmentNew$initRelationTagContainer$2", "onItemClick", "(Ljava/lang/String;)V", "0");
                }
            });
            User curUser = AccountProxyService.userService().getCurUser();
            if (curUser != null && (specialPeopleLabels = curUser.getSpecialPeopleLabels()) != null) {
                int size = ((ArrayList) c054n.b).size();
                ((ArrayList) c054n.b).clear();
                c054n.notifyItemRangeRemoved(0, size);
                ((ArrayList) c054n.b).addAll(specialPeopleLabels);
                c054n.notifyItemRangeInserted(0, ((ArrayList) c054n.b).size());
            }
            recyclerView.setAdapter(c054n);
        }
    }

    public final void setMPanelManager(C1065680djH c1065680djH) {
        this.mPanelManager = c1065680djH;
    }

    public final void setMRelationTagsContainer(View view) {
        this.mRelationTagsContainer = view;
    }

    public final void setMSavedTextStructList(List<TextExtraStruct> list) {
        this.mSavedTextStructList = list;
    }

    public final void setMUpdateListener(InterfaceC192359107e interfaceC192359107e) {
        this.mUpdateListener = interfaceC192359107e;
    }

    public final void setMWidgetManager(C1HFR c1hfr) {
        Intrinsics.checkNotNullParameter(c1hfr, "<set-?>");
        this.mWidgetManager = c1hfr;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            StatusBarUtil.LIZLLL(window);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditInputFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setSoftInputMode(48);
        }
        return dialogOnCreateDialog;
    }

    private final List<TextExtraStruct> deepClone(ArrayList<TextExtraStruct> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator<TextExtraStruct> it = arrayList.iterator();
        while (it.hasNext()) {
            TextExtraStruct textExtraStructM943clone = it.next().m943clone();
            Intrinsics.checkNotNullExpressionValue(textExtraStructM943clone, "clone(...)");
            arrayList2.add(textExtraStructM943clone);
        }
        return arrayList2;
    }

    private final void log(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("v2, SinglePage:");
        sb.append(isSinglePageMode());
        sb.append(", ");
        sb.append(str);
        RelationLog.i("edit_signature_log", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragment, com.ss.android.ugc.aweme.profile.ui.ProfileEditInputFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        List<TextExtraStruct> listDeepClone;
        ArrayList<TextExtraStruct> parcelableArrayList;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null && (parcelableArrayList = arguments.getParcelableArrayList("signature_text_extra")) != null) {
            listDeepClone = deepClone(parcelableArrayList);
        } else {
            listDeepClone = null;
        }
        this.mSavedTextStructList = listDeepClone;
        if (listDeepClone != null) {
            for (TextExtraStruct textExtraStruct : listDeepClone) {
                List<TextExtraStruct> list = this.mOriginTextStructList;
                TextExtraStruct textExtraStructM943clone = textExtraStruct.m943clone();
                Intrinsics.checkNotNullExpressionValue(textExtraStructM943clone, "clone(...)");
                list.add(textExtraStructM943clone);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragment
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onUpdateSignatureEvent(C715910Rvu event) {
        Intrinsics.checkNotNullParameter(event, "event");
        log("new: receive update signature from publish preview");
        C1329300kaT.LIZIZ = true;
        Pair<String, ArrayList<TextExtraStruct>> pairProcessSignature = processSignature();
        String first = pairProcessSignature.getFirst();
        ArrayList<TextExtraStruct> second = pairProcessSignature.getSecond();
        if (!isSinglePageMode()) {
            InterfaceC192359107e interfaceC192359107e = this.mUpdateListener;
            if (interfaceC192359107e != null) {
                interfaceC192359107e.LIZ(first, second);
                return;
            }
            return;
        }
        prepareChangeSignature(first, second, true);
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragment
    public void handleSignatureHint(int i) {
        ScrollView scrollView;
        int i2 = this.mMaxLength - i;
        if (6 <= i2) {
            if (i2 < 11) {
                handleSignatureHint$showHint(this, i2);
                TextView textView = this.mSignatureLengthHintV2;
                if (textView != null) {
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060198));
                    return;
                }
                return;
            }
            TextView textView2 = this.mSignatureLengthHintV2;
            if (textView2 != null && textView2.getVisibility() == 0 && (scrollView = this.mScrollView) != null) {
                scrollView.smoothScrollBy(0, -(textView2.getHeight() + C1214150hak.LIZ(textView2)));
            }
            TextView textView3 = this.mSignatureLengthHintV2;
            if (textView3 == null) {
                return;
            }
            textView3.setVisibility(8);
            return;
        }
        handleSignatureHint$showHint(this, i2);
        TextView textView4 = this.mSignatureLengthHintV2;
        if (textView4 == null) {
            return;
        }
        textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0601e7));
    }

    private final void sendMentionMob(List<? extends TextExtraStruct> list) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((TextExtraStruct) obj).getType() == 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (((TextExtraStruct) obj2).getType() == 1) {
                arrayList2.add(obj2);
            }
        }
        try {
            jSONObject.put("enter_from", "personal_homepage");
            JSONArray jSONArray = new JSONArray();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                jSONArray.put(((TextExtraStruct) it.next()).getUserId());
            }
            jSONObject.put("event_page", "bio");
            jSONObject.put("to_user_id", jSONArray);
            jSONObject.put("at_num", arrayList.size());
            jSONObject2.put("enter_from", "personal_homepage");
            JSONArray jSONArray2 = new JSONArray();
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                jSONArray2.put(((TextExtraStruct) it2.next()).getHashTagName());
            }
            jSONObject2.put("topic_name", jSONArray2);
            jSONObject2.put("event_page", "bio");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.pro181", "senmenm", "org/json/JSONException", ProfileManager.VERSION);
            CrashlyticsWrapper.log(e.toString());
        }
        TrackerAttributionWrapper.LJ("send_comment_at_bio", "com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragmentNew", "com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragmentNew", "sendMentionMob", "(Ljava/util/List;)V", "0", jSONObject);
        TrackerAttributionWrapper.LJ("send_topic_at_bio", "com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragmentNew", "com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragmentNew", "sendMentionMob", "(Ljava/util/List;)V", "0", jSONObject2);
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragment
    public void updateSaveBtnState(String str) {
        String string;
        ArrayList<TextExtraStruct> arrayList;
        MentionEditText mentionEditText;
        int i;
        boolean z;
        boolean z2 = false;
        if (str == null) {
            string = "";
        } else {
            int length = str.length() - 1;
            int i2 = 0;
            boolean z3 = false;
            while (i2 <= length) {
                if (!z3) {
                    i = i2;
                } else {
                    i = length;
                }
                if (Intrinsics.compare((int) str.charAt(i), 32) <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z3) {
                    if (!z) {
                        z3 = true;
                    } else {
                        i2++;
                    }
                } else if (!z) {
                    break;
                } else {
                    length--;
                }
            }
            string = str.subSequence(i2, length + 1).toString();
        }
        DmtEditText dmtEditText = this.mSignatureInput;
        if (!(dmtEditText instanceof MentionEditText) || (mentionEditText = (MentionEditText) dmtEditText) == null || (arrayList = mentionEditText.getTextExtraStructList()) == null) {
            arrayList = new ArrayList<>();
        }
        if (str == null) {
            str = "";
        }
        fixExtraStruct(string, str, arrayList);
        boolean z4 = !C541710L6g.LIZJ(string, this.mOldSignature, this.mOriginTextStructList, arrayList);
        this.isSaveBtnEnable = z4;
        if (z4) {
            enableSaveButton();
            if (string.length() > 0) {
                z2 = true;
            }
            updateShareStatus(Boolean.valueOf(z2));
            return;
        }
        disableSaveButton();
        updateShareStatus(Boolean.FALSE);
    }

    public final void checkBlankLine(final EditText editText) {
        Object objValueOf;
        Object objValueOf2;
        Object objValueOf3;
        Object objValueOf4;
        Object objValueOf5;
        MentionEditText mentionEditText;
        MentionEditText mentionEditText2;
        Intrinsics.checkNotNullParameter(editText, "editText");
        if (editText instanceof MentionEditText) {
            ((MentionEditText) editText).LIZLLL();
        }
        Editable text = editText.getText();
        if (text == null) {
            return;
        }
        final int selectionEnd = Selection.getSelectionEnd(text) - 1;
        if (selectionEnd >= text.length() || selectionEnd < 0) {
            objValueOf = "";
        } else {
            objValueOf = Character.valueOf(text.charAt(selectionEnd));
        }
        int i = selectionEnd - 1;
        if (i < 0) {
            objValueOf2 = "";
        } else {
            objValueOf2 = Character.valueOf(text.charAt(i));
        }
        int i2 = selectionEnd - 2;
        if (i2 < 0) {
            objValueOf3 = "";
        } else {
            objValueOf3 = Character.valueOf(text.charAt(i2));
        }
        int i3 = selectionEnd + 1;
        if (i3 >= text.length()) {
            objValueOf4 = "";
        } else {
            objValueOf4 = Character.valueOf(text.charAt(i3));
        }
        int i4 = selectionEnd + 2;
        if (i4 >= text.length()) {
            objValueOf5 = "";
        } else {
            objValueOf5 = Character.valueOf(text.charAt(i4));
        }
        if (Intrinsics.areEqual(text.toString(), "\n")) {
            editText.setText("");
        } else if (selectionEnd == 0 && text.length() >= 2 && text.charAt(0) == '\n') {
            if ((editText instanceof MentionEditText) && (mentionEditText2 = (MentionEditText) editText) != null) {
                mentionEditText2.setAction(new Runnable() { // from class: X.1E5f
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        editText.setSelection(0);
                    }
                });
            }
            editText.getEditableText().delete(selectionEnd, i3);
        } else if ((Intrinsics.areEqual(objValueOf, (Object) '\n') && Intrinsics.areEqual(objValueOf2, (Object) '\n') && Intrinsics.areEqual(objValueOf3, (Object) '\n')) || ((Intrinsics.areEqual(objValueOf, (Object) '\n') && Intrinsics.areEqual(objValueOf2, (Object) '\n') && Intrinsics.areEqual(objValueOf4, (Object) '\n')) || (Intrinsics.areEqual(objValueOf, (Object) '\n') && Intrinsics.areEqual(objValueOf4, (Object) '\n') && Intrinsics.areEqual(objValueOf5, (Object) '\n')))) {
            if ((editText instanceof MentionEditText) && (mentionEditText = (MentionEditText) editText) != null) {
                mentionEditText.setAction(new Runnable() { // from class: X.1E5g
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        editText.setSelection(selectionEnd);
                    }
                });
            }
            MovementMethod movementMethod = editText.getMovementMethod();
            editText.setMovementMethod(null);
            editText.getEditableText().delete(selectionEnd, i3);
            editText.setMovementMethod(movementMethod);
        }
        if (editText instanceof MentionEditText) {
            MentionEditText mentionEditText3 = (MentionEditText) editText;
            mentionEditText3.LIZIZ();
            mentionEditText3.setAction(null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initFakePopUpWindow();
        bindKeyboard();
    }

    public final void updateSignatureInEditSelfBriefActivity(String str, List<? extends TextExtraStruct> list) {
        this.mUserPresenter.updateSignature(str, list);
        DmtStatusView dmtStatusView = this.mDmtStatusView;
        if (dmtStatusView != null) {
            dmtStatusView.showLoading();
        }
    }

    public static final void handleSignatureHint$showHint(ProfileEditSignatureFragmentNew profileEditSignatureFragmentNew, int i) {
        TextView textView = profileEditSignatureFragmentNew.mSignatureLengthHintV2;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = profileEditSignatureFragmentNew.mSignatureLengthHintV2;
        if (textView2 != null) {
            textView2.setText(profileEditSignatureFragmentNew.getString(R.string.__res_0x7f1183d6, String.valueOf(i)));
        }
        ScrollView scrollView = profileEditSignatureFragmentNew.mScrollView;
        if (scrollView != null) {
            scrollView.fullScroll(130);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditInputFragment
    public boolean checkLength(EditText editText, int i) {
        Editable text;
        int length;
        if (editText != null) {
            text = editText.getText();
        } else {
            text = null;
        }
        if (text != null) {
            length = text.length();
        } else {
            length = 0;
        }
        if (length <= i) {
            return false;
        }
        DmtToast.makeNegativeToast(getActivity(), getString(R.string.__res_0x7f1156d5, String.valueOf(i))).show();
        return true;
    }

    private final void prepareChangeSignature(String str, List<? extends TextExtraStruct> list, boolean z) {
        String signature;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("new: prepareChangeSignature fromPublishPreview: ");
        sb.append(z);
        log(StringBuilderCache.release(sb));
        User curUser = AccountProxyService.userService().getCurUser();
        this.hasTriggerChangeSignature = true;
        if (curUser != null) {
            signature = curUser.getSignature();
        } else {
            signature = null;
        }
        if (!C541710L6g.LIZJ(signature, str, this.mOriginTextStructList, list)) {
            int length = str.length() - 1;
            if (length >= 0 && str.charAt(length) == '\n') {
                str = str.substring(0, length);
                Intrinsics.checkNotNullExpressionValue(str, "substring(...)");
            }
            closeKeyboardIfRefactor();
            updateSignatureInEditSelfBriefActivity(str, list);
            return;
        }
        log("new: skip update signature, content same");
        if (!z) {
            return;
        }
        EventBusWrapper.post(new C1396490mKq(false, ""));
    }

    public final void fixExtraStruct(String trimSignature, String originSignature, List<? extends TextExtraStruct> structList) {
        Intrinsics.checkNotNullParameter(trimSignature, "trimSignature");
        Intrinsics.checkNotNullParameter(originSignature, "originSignature");
        Intrinsics.checkNotNullParameter(structList, "structList");
        if (trimSignature.length() == 0 || originSignature.length() == 0 || structList.isEmpty() || TextUtils.equals(trimSignature, originSignature)) {
            return;
        }
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) originSignature, trimSignature.charAt(0), 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            C10RI.LIZIZ(new IllegalStateException("the contents of trimSignature and originSignature are different"));
            return;
        }
        for (TextExtraStruct textExtraStruct : structList) {
            textExtraStruct.setStart(textExtraStruct.getStart() - iIndexOf$default);
            textExtraStruct.setEnd(textExtraStruct.getEnd() - iIndexOf$default);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        int length;
        int length2;
        Intent intent;
        MentionEditText mentionEditText;
        MentionEditText mentionEditText2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2ac1, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        new ProfileEditSignatureFragmentNew_ViewBinding(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        EventBusWrapper.register(this);
        ButtonTitleBar buttonTitleBar = (ButtonTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.title_bar);
        this.mTitleBar = buttonTitleBar;
        buttonTitleBar.setTitle(getString(R.string.__res_0x7f112a56, C541710L6g.LIZIZ()));
        ConstraintLayout constraintLayout = this.mLayoutContainer;
        if (constraintLayout != null) {
            this.mConstraintSet.clone(constraintLayout);
        }
        DmtStatusView dmtStatusView = this.mDmtStatusView;
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(dmtStatusView.getContext()));
        }
        TextView textView = this.mSignatureTitle;
        if (textView != null) {
            textView.setText(getString(R.string.__res_0x7f116131, C541710L6g.LIZIZ()));
        }
        DmtEditText dmtEditText = this.mSignatureInput;
        String stringExtra = null;
        if ((dmtEditText instanceof MentionEditText) && (mentionEditText2 = (MentionEditText) dmtEditText) != null) {
            mentionEditText2.setMentionTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0601f2));
        }
        DmtEditText dmtEditText2 = this.mSignatureInput;
        if (dmtEditText2 != null) {
            dmtEditText2.setHint(ProfileDynamicTextHelper.LIZ(ProfileDynamicTextHelper.ProfileDynamicText.SIGNATURE_EDIT_GUIDE));
        }
        initShareSignatureContainer();
        this.mConstraintSet.connect(R.id._2___res_0x7f0abe13, 4, R.id.share_container, 3);
        this.mConstraintSet.applyTo(this.mLayoutContainer);
        List<String> specialPeopleLabels = AccountProxyService.userService().getCurUser().getSpecialPeopleLabels();
        if (specialPeopleLabels != null && !specialPeopleLabels.isEmpty()) {
            initRelationTagContainer();
            ScrollView scrollView = this.mScrollView;
            if (scrollView != null) {
                UtilsKt.LJI(PandaViewUtils.LJIIL(160.0f), scrollView);
            }
            DmtEditText dmtEditText3 = this.mSignatureInput;
            if (dmtEditText3 != null) {
                dmtEditText3.setGravity(48);
            }
            DmtEditText dmtEditText4 = this.mSignatureInput;
            if (dmtEditText4 != null) {
                dmtEditText4.setPadding(0, 0, 0, PandaViewUtils.LJIIL(8.0f));
            }
        }
        Context context = getContext();
        FragmentActivity activity = getActivity();
        DmtEditText dmtEditText5 = this.mSignatureInput;
        Intrinsics.checkNotNull(dmtEditText5, "null cannot be cast to non-null type com.ss.android.ugc.aweme.views.mention.MentionEditText");
        C1065680djH c1065680djH = new C1065680djH(context, viewGroup, activity, (MentionEditText) dmtEditText5);
        this.mPanelManager = c1065680djH;
        c1065680djH.initView();
        DmtEditText dmtEditText6 = this.mSignatureInput;
        if (dmtEditText6 != null) {
            dmtEditText6.setText(this.mOldSignature);
        }
        List<TextExtraStruct> list = this.mSavedTextStructList;
        if (list != null && !list.isEmpty()) {
            DmtEditText dmtEditText7 = this.mSignatureInput;
            if ((dmtEditText7 instanceof MentionEditText) && (mentionEditText = (MentionEditText) dmtEditText7) != null) {
                mentionEditText.setTextExtraList(this.mSavedTextStructList);
            }
        }
        DmtEditText dmtEditText8 = this.mSignatureInput;
        if (dmtEditText8 != null) {
            length = dmtEditText8.length();
        } else {
            length = 0;
        }
        handleSignatureHint(length);
        UserPresenter userPresenter = new UserPresenter();
        this.mUserPresenter = userPresenter;
        userPresenter.bindView(this);
        String str = this.mOldSignature;
        if (str == null) {
            length2 = 0;
        } else {
            length2 = str.length();
        }
        DmtEditText dmtEditText9 = this.mSignatureInput;
        if (dmtEditText9 != null) {
            dmtEditText9.setSelection(length2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mTitleBar.getStartBtn(), new ACListenerS40S0100000_2(this, 3561));
        String enterFrom = this.enterFrom;
        Intrinsics.checkNotNullExpressionValue(enterFrom, "enterFrom");
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && (intent = activity2.getIntent()) != null) {
            stringExtra = intent.getStringExtra("signature_enter_method");
        }
        C541710L6g.LIZLLL(enterFrom, stringExtra, false, false);
        updateSaveBtnState(this.mOldSignature);
        initSaveBtnView();
        View view = this.svSpareArea;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 3562));
        }
        atEnterMethod = "";
        initLargeFontMode();
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
