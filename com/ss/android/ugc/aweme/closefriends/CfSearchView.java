package com.ss.android.ugc.aweme.closefriends;

import X.C0XNL;
import X.C103Y;
import X.C10W6;
import X.C19383310lg;
import X.C19383410lh;
import X.C19383910lm;
import Y.ATListenerS644S0100000_38;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.relation.CloseFriendsInviteDialogConfig;
import com.ss.android.ugc.aweme.friends.adapter.FriendList;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class CfSearchView extends FrameLayout {
    public static final /* synthetic */ int l = 0;
    public CloseFriendsInviteAdapter a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final List<Object> i;
    public Function0<Unit> j;
    public boolean k;

    public final Function0<Unit> getOnQuitSearch() {
        return this.j;
    }

    private final View getEmptyView() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    private final ImageView getIvEditIcon() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    private final View getLine() {
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    private final RecyclerView getRecyclerView() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RecyclerView) value;
    }

    private final View getSearchBar() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    private final View getSearchResultView() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final EditText getEditView() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (EditText) value;
    }

    public final void LIZJ() {
        InputMethodManager inputMethodManager;
        getEditView().setFocusable(true);
        getEditView().setFocusableInTouchMode(true);
        getEditView().requestFocus();
        Object systemService = getContext().getSystemService("input_method");
        if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
            inputMethodManager.showSoftInput(getEditView(), 0);
        }
    }

    public final void setFromCameraPublish(boolean z) {
        this.k = z;
    }

    public final void setOnQuitSearch(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.j = function0;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.CfSearchView", "com_ss_android_ugc_aweme_closefriends_CfSearchView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setSearchSource(List<? extends Object> list) {
        ((ArrayList) this.i).clear();
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof FriendList) {
                    arrayList2.add(obj);
                }
            }
            ((ArrayList) this.i).addAll(arrayList2);
            arrayList.addAll(arrayList2);
        }
        setDisplayItems(arrayList);
    }

    private final void setDisplayItems(List<? extends Object> list) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setDisplayItems, ");
        sb.append(list.size());
        C103Y.LIZ(StringBuilderCache.release(sb));
        C19383910lm c19383910lm = new C19383910lm(list.size() - 1);
        CloseFriendsInviteAdapter closeFriendsInviteAdapter = this.a;
        if (closeFriendsInviteAdapter != null) {
            closeFriendsInviteAdapter.LLLLZIL(CollectionsKt___CollectionsKt.toMutableList((Collection) list), c19383910lm, true);
        }
        ViewExtentionKt.LIZIZ(getEmptyView(), list.isEmpty());
        ViewExtentionKt.LIZIZ(getSearchResultView(), !list.isEmpty());
    }

    public final void LIZLLL(String word) {
        FriendList friendList;
        User user;
        if (StringsKt__StringsKt.isBlank(word)) {
            setDisplayItems(CollectionsKt___CollectionsKt.toList(this.i));
            return;
        }
        Intrinsics.checkNotNullParameter(word, "word");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("search, ");
        sb.append(word);
        C103Y.LIZ(StringBuilderCache.release(sb));
        String string = StringsKt__StringsKt.trim((CharSequence) word).toString();
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = string.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        List<Object> list = this.i;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if ((next instanceof FriendList) && (friendList = (FriendList) next) != null && (user = friendList.getUser()) != null && (LIZ(user.getNickname(), lowerCase) || LIZ(UserNameUtils.LIZLLL(user), lowerCase) || LIZ(C10W6.LIZLLL(user), lowerCase))) {
                arrayList.add(next);
            }
        }
        setDisplayItems(arrayList);
    }

    public static boolean LIZ(String str, String str2) {
        if (str == null) {
            return false;
        }
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = str.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) str2, false, 2, (Object) null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CfSearchView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 116));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, BuildConfig.VERSION_CODE));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 117));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 118));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 122));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 119));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 120));
        this.i = new ArrayList();
        this.j = AFLambdaS336S0000000_38.get$arr$(128);
        View.inflate(context, R.layout.__res_0x7f0d12db, this);
    }

    public final void LIZIZ(LifecycleOwner lifecycleOwner, CloseFriendsManageViewModel closeFriendsManageViewModel, int i, CloseFriendsInviteDialogConfig closeFriendsInviteDialogConfig) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C19383310lg c19383310lgLIZ = C19383410lh.LIZ(true, i, this.k, 4);
        if (closeFriendsInviteDialogConfig != null) {
            c19383310lgLIZ.LJFF = closeFriendsInviteDialogConfig.isChooseEnterFromUseDialogScene();
        }
        CloseFriendsInviteAdapter closeFriendsInviteAdapter = new CloseFriendsInviteAdapter(lifecycleOwner, closeFriendsManageViewModel, c19383310lgLIZ);
        this.a = closeFriendsInviteAdapter;
        closeFriendsInviteAdapter.A = false;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mpf);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS922S0100000_38(this, 133));
        }
        getRecyclerView().setLayoutManager(new LinearLayoutManager(getContext()));
        getRecyclerView().setAdapter(this.a);
        getEditView().addTextChangedListener(new TextWatcher() { // from class: X.116x
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                String string;
                if (editable == null || (string = editable.toString()) == null) {
                    string = "";
                }
                this.a.LIZLLL(string);
            }
        });
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3_l_res_0x7f0ac420);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ATListenerS644S0100000_38(this, 1));
        }
    }
}
