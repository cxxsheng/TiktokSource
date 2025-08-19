package com.ss.android.ugc.aweme.teen.search.util;

import X.C0BKD;
import X.InterfaceC1311240k7L;
import Y.ACListenerS552S0100000_28;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.AnimationImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchFragment;
import com.ss.android.ugc.aweme.teen.search.services.SearchServiceImpl;
import com.ss.android.ugc.aweme.teen.search.ui.VoiceInputDialog;
import com.ss.android.ugc.aweme.teen.search.util.KeyboardHeightProvider;
import com.ss.android.ugc.aweme.teen.search.util.SearchFragmentAudioViewHelper;
import com.ss.android.ugc.aweme.teen.search.viewmodel.TeenSearchViewModel;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS42S0001000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class SearchFragmentAudioViewHelper {
    public final TeenSearchFragment LIZ;
    public final HashMap<String, String> LIZIZ;
    public final Function0<Unit> LIZJ;
    public KeyboardHeightProvider LIZLLL;
    public VoiceInputDialog LJ;
    public final Lazy LJFF;
    public final LinearLayout LJI;
    public final AnimationImageView LJII;
    public final EditText LJIIIIZZ;
    public final FrameLayout LJIIIZ;

    public final void LIZ() {
        if (SearchServiceImpl.LIZ().isVoiceSearchEnabled()) {
            UiExtKt.LJJIFFI(this.LJII, true);
            UiExtKt.LJIL(this.LJI, new ALambdaS912S0100000_28(this, 588));
        }
    }

    public final void LIZIZ() {
        long j;
        View view = this.LIZ.getView();
        if (view != null && view.getWindowToken() != null) {
            if (this.LIZLLL == null) {
                FragmentActivity fragmentActivityRequireActivity = this.LIZ.requireActivity();
                Intrinsics.checkNotNull(fragmentActivityRequireActivity);
                KeyboardHeightProvider keyboardHeightProvider = new KeyboardHeightProvider(fragmentActivityRequireActivity);
                this.LIZLLL = keyboardHeightProvider;
                keyboardHeightProvider.LJIIJJI.add(new InterfaceC1311240k7L() { // from class: X.0k3y
                    @Override // X.InterfaceC1311240k7L
                    public final void LIZ(int i) {
                        if (i > 0 && this.LIZ.LJIIIIZZ.isCursorVisible() && i < ScreenUtils.getScreenHeight(this.LIZ.LIZ.getContext()) * 0.6d) {
                            SearchFragmentAudioViewHelper searchFragmentAudioViewHelper = this.LIZ;
                            searchFragmentAudioViewHelper.getClass();
                            if (SearchServiceImpl.LIZ().isVoiceSearchEnabled()) {
                                AnimationImageView animationImageView = searchFragmentAudioViewHelper.LJII;
                                UiExtKt.LJJIFFI(animationImageView, true);
                                animationImageView.playAnimation();
                                searchFragmentAudioViewHelper.LJIIIZ.setVisibility(0);
                                UiExtKt.LJ(searchFragmentAudioViewHelper.LJIIIZ, new ALambdaS42S0001000_28(i, 13));
                                return;
                            }
                            return;
                        }
                        SearchFragmentAudioViewHelper searchFragmentAudioViewHelper2 = this.LIZ;
                        searchFragmentAudioViewHelper2.LJII.cancelAnimation();
                        searchFragmentAudioViewHelper2.LJIIIZ.setVisibility(8);
                    }
                });
            }
            final KeyboardHeightProvider keyboardHeightProvider2 = this.LIZLLL;
            if (keyboardHeightProvider2 != null) {
                TransmitHandler transmitHandler = keyboardHeightProvider2.LJII;
                Runnable runnable = new Runnable() { // from class: X.0k7D
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View view2;
                        KeyboardHeightProvider keyboardHeightProvider3 = keyboardHeightProvider2;
                        if (keyboardHeightProvider3.LIZIZ) {
                            return;
                        }
                        ViewTreeObserver viewTreeObserver = keyboardHeightProvider3.LIZJ.getViewTreeObserver();
                        KeyboardHeightProvider keyboardHeightProvider4 = keyboardHeightProvider2;
                        keyboardHeightProvider4.getClass();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserverOnGlobalLayoutListenerC1311220k7J(keyboardHeightProvider4));
                        if (!keyboardHeightProvider2.isShowing() && (view2 = keyboardHeightProvider2.LIZLLL) != null && view2.getWindowToken() != null) {
                            try {
                                KeyboardHeightProvider keyboardHeightProvider5 = keyboardHeightProvider2;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(keyboardHeightProvider5, keyboardHeightProvider5.LIZLLL, 0, 0, 0);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.sea.uti.KeyboardHeightProvider$onResume$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                    }
                };
                if (keyboardHeightProvider2.LIZIZ) {
                    j = 408;
                } else {
                    j = 0;
                }
                transmitHandler.postDelayed(runnable, j);
                keyboardHeightProvider2.LIZIZ = false;
            }
        }
    }

    public final void LIZJ(final String clickType) {
        String str;
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        if (this.LJIIIIZZ.getText().toString().length() == 0) {
            str = "search_inner_page";
        } else {
            str = "search_result";
        }
        String str2 = this.LIZIZ.get("group_id");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        eventMapBuilderNewBuilder.appendParam("click_type", clickType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_microphone_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.search.util.SearchMobHelper", "com.ss.android.ugc.aweme.teen.search.util.SearchMobHelper", "mobTeenMicrophoneClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
        Context context = this.LIZ.getContext();
        if (context != null && EzPermission.isGranted(context, "android.permission.RECORD_AUDIO")) {
            LIZLLL(clickType);
            return;
        }
        FragmentActivity activity = this.LIZ.getActivity();
        if (activity == null) {
            return;
        }
        EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity, TokenCert.Companion.with("bpea-teen_search_voice_search_request_audio"));
        ezPermissionRequestBuilderWith.permissions("android.permission.RECORD_AUDIO");
        ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0k7A
            @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
            public final void onResult(boolean z, List<String> list, List<String> list2) {
                Intrinsics.checkNotNullParameter(list, "<unused var>");
                Intrinsics.checkNotNullParameter(list2, "<unused var>");
                if (z) {
                    this.a.LIZLLL(clickType);
                    return;
                }
                SearchFragmentAudioViewHelper searchFragmentAudioViewHelper = this.a;
                Context context2 = searchFragmentAudioViewHelper.LIZ.getContext();
                if (context2 == null) {
                    return;
                }
                DmtDialog.Builder builder = new DmtDialog.Builder(context2);
                builder.setTitle(R.string.__res_0x7f118804);
                builder.setPositiveTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f061b16));
                builder.setNegativeTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f061b16));
                builder.setPositiveButton(R.string.__res_0x7f118803, new ACListenerS552S0100000_28(searchFragmentAudioViewHelper, 19));
                builder.setNegativeButton(R.string.__res_0x7f1187fe, new DialogInterface.OnClickListener() { // from class: X.0k7K
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                    }
                });
                builder.setMessage(UiExtKt.LJIILJJIL(R.string.__res_0x7f118a18));
                Dialog dialogShowDmtDialog = builder.create().showDmtDialog();
                Intrinsics.checkNotNullExpressionValue(dialogShowDmtDialog, "showDmtDialog(...)");
                C05PQ.LIZ(dialogShowDmtDialog);
            }
        });
    }

    public final void LIZLLL(String str) {
        String str2;
        Context context = this.LIZ.getContext();
        if (context != null) {
            VoiceInputDialog voiceInputDialog = this.LJ;
            if (voiceInputDialog != null && voiceInputDialog.isShowing()) {
                return;
            }
            this.LJ = new VoiceInputDialog(context, new ALambdaS912S0100000_28(this, 589));
            List list = (List) ((TeenSearchViewModel) this.LJFF.getValue()).j.getValue();
            if (list != null && !list.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    sb.append(((C0BKD) it.next()).LIZJ());
                    sb.append(UiExtKt.LJIILJJIL(R.string.__res_0x7f118a17));
                }
                VoiceInputDialog voiceInputDialog2 = this.LJ;
                if (voiceInputDialog2 != null) {
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    voiceInputDialog2.setGuessWord(string);
                }
                Pair[] pairArr = new Pair[3];
                if (this.LJIIIIZZ.getText().toString().length() == 0) {
                    str2 = "search_inner_page";
                } else {
                    str2 = "search_result";
                }
                pairArr[0] = TuplesKt.to("enter_from", str2);
                pairArr[1] = TuplesKt.to("group_id", this.LIZIZ.get("group_id"));
                pairArr[2] = TuplesKt.to("click_type", str);
                HashMap<String, String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
                VoiceInputDialog voiceInputDialog3 = this.LJ;
                if (voiceInputDialog3 != null) {
                    voiceInputDialog3.setMobMap(mapHashMapOf);
                }
            }
            VoiceInputDialog voiceInputDialog4 = this.LJ;
            if (voiceInputDialog4 != null) {
                voiceInputDialog4.setDismissByTouchOutsideCallback(this.LIZJ);
            }
            VoiceInputDialog voiceInputDialog5 = this.LJ;
            if (voiceInputDialog5 == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(voiceInputDialog5);
        }
    }

    public SearchFragmentAudioViewHelper(TeenSearchFragment fragment, HashMap<String, String> mobMap, Function0<Unit> touchOutSideCallback) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(mobMap, "mobMap");
        Intrinsics.checkNotNullParameter(touchOutSideCallback, "touchOutSideCallback");
        this.LIZ = fragment;
        this.LIZIZ = mobMap;
        this.LIZJ = touchOutSideCallback;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 960));
        this.LJI = (LinearLayout) fragment._$_findCachedViewById(R.id.b4k);
        this.LJII = (AnimationImageView) fragment._$_findCachedViewById(R.id.b3j);
        this.LJIIIIZZ = (EditText) fragment._$_findCachedViewById(R.id.z5j);
        this.LJIIIZ = (FrameLayout) fragment._$_findCachedViewById(R.id.b3k);
    }
}
