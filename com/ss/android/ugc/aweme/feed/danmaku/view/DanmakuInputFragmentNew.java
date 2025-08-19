package com.ss.android.ugc.aweme.feed.danmaku.view;

import X.C0X8F;
import X.C0X8N;
import X.C0X8O;
import X.C0X9C;
import X.C0X9G;
import X.C0X9M;
import X.C0X9O;
import X.C0X9Q;
import X.C0X9Y;
import X.C830380Wb3;
import X.C848200X9b;
import X.C848310X9m;
import X.C848330X9o;
import X.C853520XTn;
import X.InterfaceC2232808iB;
import X.InterfaceC848240X9f;
import Y.AConsumerS107S0100000_20;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.ViewModelStoreOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.ui.BaseDialogFragment;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel;
import com.ss.android.ugc.aweme.feed.danmaku.setting.DanmakuInputLengthLimitSetting;
import com.ss.android.ugc.aweme.feed.danmaku.utils.ActivityDanmakuUtils;
import com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuInputUtils;
import com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils;
import com.ss.android.ugc.aweme.feed.danmaku.view.DanmakuInputFragmentNew;
import com.ss.android.ugc.aweme.feed.danmaku.widget.DanAuthorEditText;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.utils.LimitedSizeMap;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public abstract class DanmakuInputFragmentNew extends BaseDialogFragment implements InterfaceC2232808iB {
    public static final C0X9M Companion = new Object() { // from class: X.0X9M
    };
    public static final Regex TEXT_REPLACE = new Regex("[\r|\n]+");
    public static long lastTimeSendDanmaku;
    public Disposable disposable;
    public int editMargin;
    public int editMarginHasSend;
    public IEmojiChoosePanel emojiChoosePanel;
    public View hasBondedView;
    public C0X9O keyboardFakePopupWindow;
    public int keyboardMode;
    public C0X9C params;
    public Query query;
    public boolean shouldDismissOnResume;
    public BehaviorSubject<Boolean> subject;
    public final Lazy danmakuVM$delegate = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(C0X9G.class), new ALambdaS851S0100000_20(new ALambdaS851S0100000_20((Fragment) this, 382), (Function0<? extends ViewModelStoreOwner>) 383), null);
    public final Lazy dialogShowingManager$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS851S0100000_20(this, 380));
    public C830380Wb3 userChangeListener = new C830380Wb3();

    public long getButtonUpdateDuration() {
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/danmaku/view/DanmakuInputFragmentNew";
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "DanmakuInputFragmentNew";
    }

    public void initEmojiChooseParams(EmojiChooseParams emojiChooseParams) {
        Intrinsics.checkNotNullParameter(emojiChooseParams, "emojiChooseParams");
    }

    public final int getEditMargin() {
        return this.editMargin;
    }

    public final int getEditMarginHasSend() {
        return this.editMarginHasSend;
    }

    public final View getHasBondedView() {
        return this.hasBondedView;
    }

    public final C0X9C getParams() {
        return this.params;
    }

    public final Query getQuery() {
        return this.query;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        dismissInputDialog();
    }

    private final DialogShowingManager getDialogShowingManager() {
        return (DialogShowingManager) this.dialogShowingManager$delegate.getValue();
    }

    private final void plantAccessibilityDelegate() {
        ViewCompat.setAccessibilityDelegate(requireView(), new AccessibilityDelegateCompat() { // from class: X.05A0
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                Dialog dialog = this.a.getDialog();
                if (dialog != null && dialog.isShowing()) {
                    info.addAction(1048576);
                    info.setDismissable(true);
                } else {
                    info.setDismissable(false);
                }
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean performAccessibilityAction(View host, int i, Bundle bundle) {
                Dialog dialog;
                Intrinsics.checkNotNullParameter(host, "host");
                if (i == 1048576 && (dialog = this.a.getDialog()) != null && dialog.isShowing()) {
                    this.a.dismissInputDialog();
                    return true;
                }
                return super.performAccessibilityAction(host, i, bundle);
            }
        });
    }

    public final C0X9G getDanmakuVM() {
        return (C0X9G) this.danmakuVM$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        IEmojiChoosePanel iEmojiChoosePanel = this.emojiChoosePanel;
        if (iEmojiChoosePanel != null) {
            iEmojiChoosePanel.onDestroy();
        }
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Disposable disposable = this.disposable;
        if (disposable != null) {
            disposable.dispose();
            this.disposable = null;
        }
        this.query = null;
    }

    public final void resetKeyboardListener() {
        C0X9O c0x9o = this.keyboardFakePopupWindow;
        if (c0x9o != null) {
            c0x9o.LIZ();
        }
        this.keyboardFakePopupWindow = null;
        initKeyBord();
    }

    public boolean canShowAuthorSend() {
        InterfaceC848240X9f interfaceC848240X9f;
        C0X9C c0x9c = this.params;
        Aweme aweme = null;
        if (c0x9c != null) {
            interfaceC848240X9f = c0x9c.LJIJJ;
        } else {
            interfaceC848240X9f = null;
        }
        if (!(interfaceC848240X9f instanceof C0X8N)) {
            Lazy lazy = DanmakuInputUtils.LIZ;
            if (c0x9c != null) {
                aweme = c0x9c.LIZ;
            }
            if (DanmakuInputUtils.LIZ(aweme)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // androidx.fragment.app.DialogFragment
    @Deprecated(message = "不要直接使用", replaceWith = @ReplaceWith(expression = "com.ss.android.ugc.aweme.feed.danmaku.view.DanmakuInputFragmentNew.dismissInputDialog", imports = {}))
    public void dismiss() {
        View viewViewNullable;
        Query queryFind;
        AhaUtil.Companion.getClass();
        Query query = this.query;
        if (query != null && (queryFind = query.find(R.id.fm7)) != null) {
            viewViewNullable = queryFind.viewNullable();
        } else {
            viewViewNullable = null;
        }
        KeyboardUtils.dismissKeyboard(viewViewNullable);
        super.dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment
    @Deprecated(message = "不要直接使用", replaceWith = @ReplaceWith(expression = "com.ss.android.ugc.aweme.feed.danmaku.view.DanmakuInputFragmentNew.dismissInputDialog", imports = {}))
    public void dismissAllowingStateLoss() {
        View viewViewNullable;
        Query queryFind;
        AhaUtil.Companion.getClass();
        Query query = this.query;
        if (query != null && (queryFind = query.find(R.id.fm7)) != null) {
            viewViewNullable = queryFind.viewNullable();
        } else {
            viewViewNullable = null;
        }
        KeyboardUtils.dismissKeyboard(viewViewNullable);
        super.dismissAllowingStateLoss();
    }

    public final int getTextMaxLength() {
        Integer num;
        C0X9C c0x9c = this.params;
        if (c0x9c != null && (num = c0x9c.LJIJI) != null) {
            return num.intValue();
        }
        Lazy lazy = DanmakuInputLengthLimitSetting.LIZ;
        return ((Number) DanmakuInputLengthLimitSetting.LIZ.getValue()).intValue();
    }

    public final boolean isLandscape() {
        C0X9C c0x9c = getDanmakuVM().a;
        boolean z = false;
        if (c0x9c != null && c0x9c.LIZJ == 1) {
            z = true;
        }
        return !z;
    }

    private final void initKeyBord() {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        View viewRequireView = requireView();
        Intrinsics.checkNotNullExpressionValue(viewRequireView, "requireView(...)");
        C0X9O c0x9o = new C0X9O(contextRequireContext, viewRequireView);
        this.keyboardFakePopupWindow = c0x9o;
        c0x9o.i = new C0X9Q() { // from class: X.0X9I
            @Override // X.C0X9Q
            public final void onClosed() {
                DanmakuInputFragmentNew danmakuInputFragmentNew = this.LIZ;
                if (danmakuInputFragmentNew.keyboardMode == 0) {
                    danmakuInputFragmentNew.dismissInputDialog();
                }
            }

            @Override // X.C0X9Q
            public final void onOpened(int i) {
                Query queryFind;
                View viewViewNullable;
                ViewGroup.LayoutParams layoutParams;
                Query queryFind2;
                View viewViewNullable2;
                Query queryFind3;
                View viewViewNullable3;
                ViewGroup.LayoutParams layoutParams2;
                String str;
                boolean zIsLandscape = this.LIZ.isLandscape();
                List<C0XDW> list = KeyboardUtils.LIZ;
                Lazy lazy = C568930MCy.LIZ;
                if (i > 0) {
                    Object value = C568930MCy.LIZ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    Keva keva = (Keva) value;
                    if (zIsLandscape) {
                        str = "height_land";
                    } else {
                        str = "height";
                    }
                    keva.storeInt(str, i);
                }
                Query query = this.LIZ.getQuery();
                if (query != null && (queryFind = query.find(R.id.fm__res_0x7f0a28c8)) != null && (viewViewNullable = queryFind.viewNullable()) != null && (layoutParams = viewViewNullable.getLayoutParams()) != null) {
                    if (i != layoutParams.height) {
                        Query query2 = this.LIZ.getQuery();
                        if (query2 != null && (queryFind3 = query2.find(R.id.fm__res_0x7f0a28c8)) != null && (viewViewNullable3 = queryFind3.viewNullable()) != null && (layoutParams2 = viewViewNullable3.getLayoutParams()) != null) {
                            layoutParams2.height = i;
                        }
                        Query query3 = this.LIZ.getQuery();
                        if (query3 != null && (queryFind2 = query3.find(R.id.fm__res_0x7f0a28c8)) != null && (viewViewNullable2 = queryFind2.viewNullable()) != null) {
                            viewViewNullable2.requestLayout();
                        }
                    }
                    DanmakuInputFragmentNew danmakuInputFragmentNew = this.LIZ;
                    if (danmakuInputFragmentNew.keyboardMode == 1) {
                        danmakuInputFragmentNew.switchToSystemKeyboard();
                    }
                }
            }
        };
        final C0X9O c0x9o2 = this.keyboardFakePopupWindow;
        if (c0x9o2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(c0x9o2.getContentView().getViewTreeObserver(), c0x9o2);
            TimonTransmit.android_view_View_post(c0x9o2.b, new Runnable() { // from class: X.0X9J
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0X9O c0x9o3 = c0x9o2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(c0x9o3, c0x9o3.b, 0, 0, 0);
                }
            });
        }
    }

    public final void dismissInputDialog() {
        if (getLifecycle().getCurrentState().compareTo(Lifecycle.State.STARTED) < 0) {
            this.shouldDismissOnResume = true;
            return;
        }
        try {
            dismiss();
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.v.dan11", "disinpdi", "java/lang/IllegalStateException", ProfileManager.VERSION);
            dismissAllowingStateLoss();
        }
    }

    private final void initTextChangeObservable() {
        Query queryFind;
        CharSequence text;
        BehaviorSubject<Boolean> behaviorSubjectCreate = BehaviorSubject.create();
        this.subject = behaviorSubjectCreate;
        this.disposable = behaviorSubjectCreate.debounce(50L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(this, 163), 25));
        Query query = this.query;
        boolean z = false;
        if (query != null && (queryFind = query.find(R.id.fm7)) != null && (text = queryFind.getText()) != null && text.length() > 0) {
            z = true;
        }
        updateSendButton(z);
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onResume() {
        Aweme aweme;
        String aid;
        super.onResume();
        if (this.shouldDismissOnResume) {
            this.shouldDismissOnResume = false;
            dismissInputDialog();
            return;
        }
        IEmojiChoosePanel iEmojiChoosePanel = this.emojiChoosePanel;
        if (iEmojiChoosePanel != null) {
            iEmojiChoosePanel.onResume();
        }
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            ((C0X9Y) ViewModelProviders.of(parentFragment).get(C0X9Y.class)).a.setValue(Unit.INSTANCE);
        }
        C0X9C c0x9c = this.params;
        if (c0x9c != null && (aweme = c0x9c.LIZ) != null && (aid = aweme.getAid()) != null) {
            LimitedSizeMap<String, Long> limitedSizeMap = TrackUtils.LJ;
            if (limitedSizeMap.get(aid) == null) {
                limitedSizeMap.put(aid, Long.valueOf(System.currentTimeMillis()));
            }
            LimitedSizeMap<String, Long> limitedSizeMap2 = TrackUtils.LJFF;
            if (limitedSizeMap2.get(aid) == null) {
                limitedSizeMap2.put(aid, Long.valueOf(System.currentTimeMillis()));
            }
        }
    }

    public void switchToSystemKeyboard() {
        View viewViewNullable;
        Query queryFind;
        Query queryFind2;
        Query queryFind3;
        AppCompatImageView appCompatImageView;
        this.keyboardMode = 0;
        Query query = this.query;
        if (query != null && (queryFind3 = query.find(R.id.fm0)) != null && (appCompatImageView = (AppCompatImageView) queryFind3.viewNullable()) != null) {
            appCompatImageView.setContentDescription("表情");
            appCompatImageView.setImageResource(R.drawable.__res_0x7f082c46);
        }
        Query query2 = this.query;
        if (query2 != null && (queryFind2 = query2.find(R.id.fm_)) != null) {
            queryFind2.gone();
        }
        Query query3 = this.query;
        if (query3 != null && (queryFind = query3.find(R.id.fm7)) != null) {
            viewViewNullable = queryFind.viewNullable();
        } else {
            viewViewNullable = null;
        }
        KeyboardUtils.openKeyboardImplicit(viewViewNullable);
    }

    public final void updateInputGravity() {
        Query queryFind;
        TextView textView;
        Query queryFind2;
        TextView textView2;
        Query queryFind3;
        TextView textView3;
        Query queryFind4;
        TextView textView4;
        Query query = this.query;
        int length = 0;
        if (query != null && (queryFind2 = query.find(R.id.fm7)) != null && (textView2 = (TextView) queryFind2.viewNullable()) != null && textView2.getLineCount() == 1) {
            int textMaxLength = getTextMaxLength();
            Query query2 = this.query;
            if (query2 != null && (queryFind4 = query2.find(R.id.fm7)) != null && (textView4 = (TextView) queryFind4.viewNullable()) != null) {
                length = textView4.length();
            }
            if (textMaxLength - length >= 0) {
                Query query3 = this.query;
                if (query3 != null && (queryFind3 = query3.find(R.id.fm7)) != null && (textView3 = (TextView) queryFind3.viewNullable()) != null) {
                    textView3.setGravity(8388627);
                    return;
                }
                return;
            }
        }
        Query query4 = this.query;
        if (query4 == null || (queryFind = query4.find(R.id.fm7)) == null || (textView = (TextView) queryFind.viewNullable()) == null) {
            return;
        }
        textView.setGravity(8388659);
    }

    public void switchToCustomKeyboard() {
        View viewViewNullable;
        String authorUid;
        Query queryFind;
        Query queryFind2;
        Query queryFind3;
        AppCompatImageView appCompatImageView;
        C0X9C c0x9c = getDanmakuVM().a;
        if (c0x9c == null) {
            return;
        }
        this.keyboardMode = 1;
        Query query = this.query;
        if (query != null && (queryFind3 = query.find(R.id.fm0)) != null && (appCompatImageView = (AppCompatImageView) queryFind3.viewNullable()) != null) {
            appCompatImageView.setContentDescription("键盘");
            appCompatImageView.setImageResource(R.drawable.__res_0x7f082d59);
        }
        Query query2 = this.query;
        if (query2 != null && (queryFind2 = query2.find(R.id.fm_)) != null) {
            queryFind2.visible();
        }
        Query query3 = this.query;
        String aid = null;
        if (query3 != null && (queryFind = query3.find(R.id.fm7)) != null) {
            viewViewNullable = queryFind.viewNullable();
        } else {
            viewViewNullable = null;
        }
        KeyboardUtils.dismissKeyboard(viewViewNullable);
        Aweme aweme = c0x9c.LIZ;
        String str = c0x9c.LJIILL;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        Aweme aweme2 = c0x9c.LIZ;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        }
        boolean zIsLandscape = isLandscape();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("tab_name", "system");
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, "danmaku");
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        C848310X9m.LIZIZ(eventMapBuilderNewBuilder, zIsLandscape);
        C848310X9m.LIZLLL(eventMapBuilderNewBuilder, aweme);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_emoji_board", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "reportEmojiBoardShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "0");
    }

    public final boolean onSendClick() {
        Query queryFind;
        CharSequence text;
        CharSequence charSequenceTrim;
        String strReplace;
        Object objCreateFailure;
        boolean z;
        QLiveData<C0X8O> qLiveData;
        Query queryFind2;
        AppCompatEditText appCompatEditText;
        Editable text2;
        String aid;
        QLiveData<C0X8O> qLiveData2;
        Query queryFind3;
        DanAuthorEditText danAuthorEditText;
        Exception exc;
        C0X9C c0x9c = getDanmakuVM().a;
        if (c0x9c == null) {
            return false;
        }
        Query query = this.query;
        String aid2 = null;
        if (query != null && (queryFind = query.find(R.id.fm7)) != null && (text = queryFind.getText()) != null && (charSequenceTrim = StringsKt__StringsKt.trim(text)) != null && (strReplace = TEXT_REPLACE.replace(charSequenceTrim, "")) != null && !StringsKt__StringsKt.isBlank(strReplace)) {
            if (strReplace.length() > getTextMaxLength()) {
                DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), c0x9c.LJI);
                return false;
            }
            if (c0x9c.LJIIIIZZ) {
                if (System.currentTimeMillis() - lastTimeSendDanmaku < 5000) {
                    DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), c0x9c.LJII, null, null, 0, true, null, false, 220, null);
                    return false;
                }
                lastTimeSendDanmaku = System.currentTimeMillis();
            }
            try {
                objCreateFailure = (C0X9Y) ViewModelProviders.of(requireParentFragment()).get(C0X9Y.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.dan.v.dan11", "osencl", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                if (thM1869exceptionOrNullimpl instanceof Exception) {
                    exc = (Exception) thM1869exceptionOrNullimpl;
                } else {
                    exc = null;
                }
                CrashlyticsWrapper.catchException(exc);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            C0X9Y c0x9y = (C0X9Y) objCreateFailure;
            Query query2 = this.query;
            if (query2 != null && (queryFind3 = query2.find(R.id.fm7)) != null && (danAuthorEditText = (DanAuthorEditText) queryFind3.viewNullable()) != null && danAuthorEditText.getShowAuthorTag()) {
                z = true;
            } else {
                z = false;
            }
            Function2<? super String, Object, Boolean> function2 = c0x9c.LJIL;
            if (function2 != null) {
                if (!function2.invoke(strReplace, c0x9c.LJIJJ).booleanValue()) {
                    return false;
                }
                if (c0x9y != null && (qLiveData2 = c0x9y.b) != null) {
                    C0X8O c0x8o = new C0X8O(strReplace, c0x9c.LJIJJ);
                    c0x8o.LIZJ = z;
                    qLiveData2.postValue(c0x8o);
                }
            } else {
                HashMap<CharSequence, Long> map = C848330X9o.LIZ;
                String str = c0x9c.LJIILL;
                Aweme aweme = c0x9c.LIZ;
                boolean zIsLandscape = isLandscape();
                if (strReplace.length() != 0) {
                    HashMap<CharSequence, Long> map2 = C848330X9o.LIZ;
                    map2.clear();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    map2.put(strReplace, Long.valueOf(jCurrentTimeMillis));
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", str);
                    if (aweme != null) {
                        aid2 = aweme.getAid();
                    }
                    eventMapBuilderNewBuilder.appendParam("group_id", aid2);
                    eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_CONTENT, (Object) strReplace);
                    eventMapBuilderNewBuilder.appendParam("current_time", jCurrentTimeMillis);
                    eventMapBuilderNewBuilder.appendParam("is_landscape_status", zIsLandscape ? 1 : 0);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("pub_danmaku_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.danmaku.statistic.DanmakuBusinessStatisticHelper", "com.ss.android.ugc.aweme.feed.danmaku.statistic.DanmakuBusinessStatisticHelper", "onDanmakuPost", "(Ljava/lang/CharSequence;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Z)V", "0");
                }
                if (c0x9y != null && (qLiveData = c0x9y.b) != null) {
                    C0X8O c0x8o2 = new C0X8O(strReplace, c0x9c.LJIJJ);
                    c0x8o2.LIZJ = z;
                    qLiveData.postValue(c0x8o2);
                }
            }
            Aweme aweme2 = c0x9c.LIZ;
            if (aweme2 != null && (aid = aweme2.getAid()) != null) {
                LimitedSizeMap<String, Long> limitedSizeMap = TrackUtils.LJI;
                if (limitedSizeMap.get(aid) == null) {
                    limitedSizeMap.put(aid, Long.valueOf(System.currentTimeMillis()));
                }
            }
            Query query3 = this.query;
            if (query3 != null && (queryFind2 = query3.find(R.id.fm7)) != null && (appCompatEditText = (AppCompatEditText) queryFind2.viewNullable()) != null && (text2 = appCompatEditText.getText()) != null) {
                text2.clear();
            }
            dismissInputDialog();
            return true;
        }
        DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), c0x9c.LJFF);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void bindView() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 574
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.view.DanmakuInputFragmentNew.bindView():void");
    }

    public final void setHasBondedView(View view) {
        this.hasBondedView = view;
    }

    public final void setParams(C0X9C c0x9c) {
        this.params = c0x9c;
    }

    public final void setQuery(Query query) {
        this.query = query;
    }

    public void updateSendButton(boolean z) {
        IEmojiChoosePanel iEmojiChoosePanel = this.emojiChoosePanel;
        if (iEmojiChoosePanel != null) {
            iEmojiChoosePanel.onInputTextChanged(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        DialogShowingManager dialogShowingManager = getDialogShowingManager();
        if (dialogShowingManager != null) {
            dialogShowingManager.setDanmaInputPanelShowing(true);
        }
    }

    public void showAuthorTag(boolean z) {
        Query queryFind;
        DanAuthorEditText danAuthorEditText;
        Query query = this.query;
        if (query != null && (queryFind = query.find(R.id.fm7)) != null && (danAuthorEditText = (DanAuthorEditText) queryFind.viewNullable()) != null) {
            danAuthorEditText.setAuthorTagVisibility(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C0X9C c0x9c = this.params;
        if (c0x9c != null) {
            C0X9G danmakuVM = getDanmakuVM();
            danmakuVM.getClass();
            danmakuVM.a = c0x9c;
        }
        setStyle(1, R.style.__res_0x7f12079b);
        this.editMargin = (int) UIUtils.dip2Px(getContext(), 12.0f);
        this.editMarginHasSend = (int) UIUtils.dip2Px(getContext(), 76.0f);
        CrashlyticsWrapper.log("DanmakuInputFragmentNew", "onCreate");
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        DanmakuInputDialog danmakuInputDialog = new DanmakuInputDialog(contextRequireContext, getTheme());
        Window window = danmakuInputDialog.getWindow();
        if (window != null) {
            window.setWindowAnimations(R.style.__res_0x7f12079f);
        }
        Window window2 = danmakuInputDialog.getWindow();
        if (window2 != null) {
            AhaUtil.Companion.getClass();
            C853520XTn.LJIILL(window2);
        }
        danmakuInputDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0X9H
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                Function0<Unit> function0;
                C0X9C params = this.a.getParams();
                if (params != null && (function0 = params.LJIIL) != null) {
                    function0.invoke();
                }
            }
        });
        return danmakuInputDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        C0X9O c0x9o = this.keyboardFakePopupWindow;
        if (c0x9o != null) {
            c0x9o.LIZ();
        }
        this.keyboardFakePopupWindow = null;
        DialogShowingManager dialogShowingManager = getDialogShowingManager();
        if (dialogShowingManager != null) {
            dialogShowingManager.setDanmaInputPanelShowing(false);
        }
        C0X9C c0x9c = getDanmakuVM().a;
        if (c0x9c != null && (function0 = c0x9c.LJIIJJI) != null) {
            function0.invoke();
        }
        this.userChangeListener.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (!Intrinsics.areEqual(view, this.hasBondedView)) {
            bindView();
            initTextChangeObservable();
        }
        C0X9C c0x9c = this.params;
        if (c0x9c != null && c0x9c.LJIILLIIL) {
            view.setBackgroundColor(436207616);
        }
        initKeyBord();
        this.userChangeListener.LIZ(new ALambdaS851S0100000_20(this, 381));
        CrashlyticsWrapper.log("DanmakuInputFragmentNew", "onViewCreated");
        ActivityDanmakuUtils activityDanmakuUtils = ActivityDanmakuUtils.LIZ;
        ActivityDanmakuUtils.LJ();
    }

    private final void updateInputHintString(CharSequence charSequence, CharSequence charSequence2) throws Resources.NotFoundException {
        Query queryFind;
        final DanAuthorEditText danAuthorEditText;
        if (charSequence2 == null) {
            if (canShowAuthorSend()) {
                Lazy lazy = DanmakuInputUtils.LIZ;
                try {
                    charSequence = AppContextManager.INSTANCE.getApplicationContext().getResources().getString(R.string.__res_0x7f112f78);
                    Intrinsics.checkNotNull(charSequence);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ut.dan23", "gaut2inphin", "java/lang/Exception", ProfileManager.VERSION);
                    charSequence = "";
                }
            }
        } else {
            charSequence = charSequence2;
        }
        Query query = this.query;
        if (query != null && (queryFind = query.find(R.id.fm7)) != null && (danAuthorEditText = (DanAuthorEditText) queryFind.viewNullable()) != null) {
            danAuthorEditText.a = charSequence;
            TimonTransmit.android_view_View_post(danAuthorEditText, new Runnable() { // from class: X.0X9L
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    danAuthorEditText.LIZIZ();
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        InterfaceC848240X9f interfaceC848240X9f;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d113e, viewGroup, false);
        C0X9C c0x9c = this.params;
        if (c0x9c != null) {
            interfaceC848240X9f = c0x9c.LJIJJ;
        } else {
            interfaceC848240X9f = null;
        }
        if (interfaceC848240X9f instanceof C848200X9b) {
            C0X8F.LIZ.getClass();
            if (C0X8F.LIZIZ.getBoolean("need_input_tip", true)) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fnn);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
        }
        this.query = new Query(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
