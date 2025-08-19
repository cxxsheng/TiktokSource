package com.ss.android.ugc.aweme.emoji.store.store.search.ui;

import X.AbstractActivityC1297010jkO;
import X.C0BCD;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1474605jB;
import X.C1740810vIC;
import X.C1741860vJt;
import X.C1742570vL2;
import X.C1742750vLK;
import X.C1742780vLN;
import X.C1742960vLf;
import X.InterfaceC1229704km;
import X.InterfaceC1512505pI;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS116S0100000_29;
import Y.ATListenerS640S0100000_34;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiExtParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.pop.PopHelper;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.store.ListViewModel;
import com.ss.android.ugc.aweme.emoji.store.StoreManager;
import com.ss.android.ugc.aweme.emoji.store.model.response.ResourcesListAggregationResponse;
import com.ss.android.ugc.aweme.emoji.store.store.search.model.EmojiSearchHotWordResponse;
import com.ss.android.ugc.aweme.emoji.store.store.search.ui.EmojiStoreSearchActivity;
import com.ss.android.ugc.aweme.emoji.utils.EmojiColumnsHelper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS134S0101000_34;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.ALambdaS971S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class EmojiStoreSearchActivity extends AbstractActivityC1297010jkO {
    public static final /* synthetic */ int q = 0;
    public C1742750vLK d;
    public boolean i;
    public boolean j;
    public int k;
    public EmojiChooseParams l;
    public boolean n;
    public Map<Integer, View> a = new LinkedHashMap();
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 125));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 131));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 130));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 129));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 128));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 132));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9702m = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, NitaOptAB.OPEN_ALL));
    public String o = "";
    public String p = "";

    public final ImageView X3() {
        return (ImageView) this.g.getValue();
    }

    public final EditText Y3() {
        return (EditText) this.f.getValue();
    }

    public final RecyclerView Z3() {
        return (RecyclerView) this.e.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        KeyboardUtils.dismissKeyboard(Y3());
        super.finish();
        overridePendingTransition(0, 0);
    }

    public final DmtStatusView getStatusView() {
        return (DmtStatusView) this.c.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        super.setStatusBarColor();
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.BGPrimary);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (getStatusView().getVisibility() != 0 && Z3().getVisibility() != 0) {
            super.onBackPressed();
            return;
        }
        getStatusView().setVisibility(8);
        Z3().setVisibility(8);
        Y3().setText(new SpannableStringBuilder(""));
    }

    public final void a4() {
        if (!this.i) {
            DmtDefaultView dmtDefaultView = new DmtDefaultView(this, null);
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(this);
            builder.LJFF(getString(R.string.__res_0x7f112af4));
            builder.LIZJ(getString(R.string.__res_0x7f112af3));
            dmtDefaultView.setStatus(builder.build());
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(dmtDefaultView, new ATListenerS640S0100000_34(this, 3));
            DmtStatusView statusView = getStatusView();
            DmtStatusView.Builder builder2 = new DmtStatusView.Builder(this);
            builder2.setErrorView(dmtDefaultView);
            statusView.setBuilder(builder2);
            this.i = true;
        }
        getStatusView().reset();
        Z3().setVisibility(8);
        getStatusView().setVisibility(0);
        getStatusView().showError();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        Resources resources;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        if (this.n && Z3().getVisibility() == 0) {
            C1742750vLK c1742750vLK = this.d;
            if (c1742750vLK == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchResultAdapter");
                c1742750vLK = null;
            }
            Collection<C1742780vLN> collection = c1742750vLK.mItems;
            Intrinsics.checkNotNullExpressionValue(collection, "getData(...)");
            for (C1742780vLN c1742780vLN : collection) {
                if (c1742780vLN != null && (resources = c1742780vLN.LIZIZ) != null) {
                    resources.setAdd(C1740810vIC.LIZIZ(resources.getId()));
                }
            }
            c1742750vLK.notifyDataSetChanged();
            this.n = false;
        }
    }

    @Override // X.AbstractActivityC1297010jkO, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        KeyboardUtils.LIZJ(this, 2, 15);
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.em.sto.sto.sea.ui.emo25", "com_ss_android_ugc_aweme_emoji_store_store_search_ui_EmojiStoreSearchActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.em.sto.sto.sea.ui.emo25", "com_ss_android_ugc_aweme_emoji_store_store_search_ui_EmojiStoreSearchActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Subscribe
    public final void onStoreEmojiChange(C1741860vJt c1741860vJt) {
        if (c1741860vJt != null) {
            if (c1741860vJt.LIZIZ == 1 || c1741860vJt.LIZIZ == 2) {
                this.n = true;
            }
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = this.a.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0vGz] */
    @Override // X.AbstractActivityC1297010jkO, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Object obj;
        EmojiChooseParams emojiChooseParams;
        int callerType;
        String name = EmojiStoreSearchActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        C1742570vL2.LIZLLL("enter_store_search_perf");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0f64);
        Bundle extras = getIntent().getExtras();
        C1742750vLK c1742750vLK = null;
        if (extras != null) {
            obj = extras.get("emoji_choose_params");
        } else {
            obj = null;
        }
        if (obj instanceof EmojiChooseParams) {
            emojiChooseParams = (EmojiChooseParams) obj;
        } else {
            emojiChooseParams = null;
        }
        this.l = emojiChooseParams;
        if (emojiChooseParams != null) {
            callerType = emojiChooseParams.getCallerType();
        } else {
            callerType = 0;
        }
        this.k = callerType;
        this.d = new C1742750vLK(Z3(), this.k, new C0BCD() { // from class: X.0vGz
            @Override // X.C0BCD
            public final void LJ() {
            }

            @Override // X.C0BCD
            public final void LIZJ(Resources resources) {
                boolean z;
                String chatType;
                String chatType2;
                EmojiExtParams emojiExtParams;
                EmojiExtParams emojiExtParams2;
                EmojiExtParams emojiExtParams3;
                if (resources != null) {
                    EmojiStoreSearchActivity emojiStoreSearchActivity = this.LIZ;
                    long id = resources.getId();
                    if (emojiStoreSearchActivity.k == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    EmojiChooseParams emojiChooseParams2 = emojiStoreSearchActivity.l;
                    String convId = null;
                    if (emojiChooseParams2 != null && (emojiExtParams3 = emojiChooseParams2.extParams) != null) {
                        chatType = emojiExtParams3.getChatType();
                    } else {
                        chatType = null;
                    }
                    EmojiBusinessMobHelper.LIZJ(id, "search_page", "single_click", chatType, z);
                    long id2 = resources.getId();
                    int i = emojiStoreSearchActivity.k;
                    EmojiChooseParams emojiChooseParams3 = emojiStoreSearchActivity.l;
                    if (emojiChooseParams3 != null && (emojiExtParams2 = emojiChooseParams3.extParams) != null) {
                        chatType2 = emojiExtParams2.getChatType();
                    } else {
                        chatType2 = null;
                    }
                    EmojiChooseParams emojiChooseParams4 = emojiStoreSearchActivity.l;
                    if (emojiChooseParams4 != null && (emojiExtParams = emojiChooseParams4.extParams) != null) {
                        convId = emojiExtParams.getConvId();
                    }
                    C1742300vKb.LIZ(i, id2, emojiStoreSearchActivity, chatType2, convId, false);
                }
            }

            @Override // X.C0BCD
            public final void LIZIZ(int i, Resources resources) {
                boolean z;
                if (resources != null && resources.isAdd()) {
                    StoreManager.LJFF(resources, new ALambdaS134S0101000_34(this.LIZ, i, 2));
                    return;
                }
                EmojiStoreSearchActivity emojiStoreSearchActivity = this.LIZ;
                if (emojiStoreSearchActivity.k == 0) {
                    z = true;
                } else {
                    z = false;
                }
                StoreManager.LIZ(new ALambdaS134S0101000_34(emojiStoreSearchActivity, i, 3), emojiStoreSearchActivity, resources, "search_page", z, i);
            }

            @Override // X.C0BCD
            public final void LIZLLL(Resources resources, int i, View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                LIZIZ(i, resources);
            }

            @Override // X.C0BCD
            public final void LIZ(int i, View v, Emoji emoji) {
                String chatType;
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(emoji, "emoji");
                KeyboardUtils.dismissKeyboard(v);
                boolean z = false;
                int iLIZLLL = EmojiColumnsHelper.LIZLLL(0, 0);
                EmojiStoreSearchActivity emojiStoreSearchActivity = this.LIZ;
                EmojiChooseParams emojiChooseParams2 = emojiStoreSearchActivity.l;
                if (emojiChooseParams2 != null) {
                    C1739040vFL c1739040vFL = new C1739040vFL();
                    c1739040vFL.LIZ.LIZ = "search_emoji_preview";
                    if (emojiChooseParams2.getCallerType() == 0) {
                        z = true;
                    }
                    C1739000vFH c1739000vFH = c1739040vFL.LIZ;
                    c1739000vFH.LIZIZ = z;
                    c1739000vFH.LIZLLL = "single_click";
                    c1739040vFL.LIZ("store");
                    EmojiExtParams emojiExtParams = emojiChooseParams2.extParams;
                    if (emojiExtParams == null || (chatType = emojiExtParams.getChatType()) == null) {
                        chatType = "";
                    }
                    C1739000vFH c1739000vFH2 = c1739040vFL.LIZ;
                    c1739000vFH2.LJIIJ = chatType;
                    BaseEmoji baseEmoji = new BaseEmoji();
                    baseEmoji.LIZLLL = emoji;
                    C1739530vG8 c1739530vG8 = new C1739530vG8(v, baseEmoji, c1739000vFH2, -1);
                    c1739530vG8.LJ = i % iLIZLLL;
                    c1739530vG8.LJI = emojiChooseParams2;
                    c1739530vG8.LJIIJ = true;
                    c1739530vG8.LJIIL = true;
                    ((PopHelper) emojiStoreSearchActivity.f9702m.getValue()).LIZ(c1739530vG8);
                }
            }
        });
        overridePendingTransition(0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.bz6), new ACListenerS40S0100000_2(this, 1960));
        Y3().addTextChangedListener(new TextWatcher() { // from class: X.0vLa
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                String string;
                EmojiStoreSearchActivity emojiStoreSearchActivity = this.a;
                if (charSequence == null || (string = charSequence.toString()) == null) {
                    string = "";
                }
                emojiStoreSearchActivity.p = string;
                if (charSequence != null && charSequence.length() != 0) {
                    String string2 = charSequence.toString();
                    if (string2 != null) {
                        C1742810vLQ.LIZ = 0L;
                        C1742810vLQ.LIZIZ = 0L;
                        C1742810vLQ.LIZJ = 0L;
                        C1742810vLQ.LIZLLL = new C1742790vLO(string2, false);
                        C1742810vLQ.LIZ = System.currentTimeMillis();
                    }
                    this.a.X3().setVisibility(0);
                    if (NetworkUtils.isNetworkAvailable(this.a)) {
                        if (Intrinsics.areEqual(charSequence.toString(), this.a.o)) {
                            C1742900vLZ c1742900vLZ = (C1742900vLZ) this.a.h.getValue();
                            String keyWord = this.a.o;
                            c1742900vLZ.getClass();
                            Intrinsics.checkNotNullParameter(keyWord, "keyWord");
                            c1742900vLZ.dl1(keyWord, true);
                            return;
                        }
                        C1742750vLK c1742750vLK2 = this.a.d;
                        if (c1742750vLK2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("searchResultAdapter");
                            c1742750vLK2 = null;
                        }
                        c1742750vLK2.setShowFooter(false);
                        this.a.o = charSequence.toString();
                        C1742900vLZ c1742900vLZ2 = (C1742900vLZ) this.a.h.getValue();
                        String keyWord2 = this.a.o;
                        c1742900vLZ2.getClass();
                        Intrinsics.checkNotNullParameter(keyWord2, "keyWord");
                        c1742900vLZ2.e = null;
                        c1742900vLZ2.f = null;
                        if (Intrinsics.areEqual(keyWord2, C1742810vLQ.LIZLLL.LIZ)) {
                            C1742810vLQ.LIZIZ = System.currentTimeMillis();
                        }
                        c1742900vLZ2.dl1(keyWord2, false);
                        return;
                    }
                    this.a.a4();
                    return;
                }
                this.a.getStatusView().setVisibility(8);
                this.a.Z3().setVisibility(8);
                this.a.X3().setVisibility(8);
            }
        });
        TimonTransmit.android_view_View_postDelayed(Y3(), new Runnable() { // from class: X.0vLe
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.Y3().requestFocus();
                KeyboardUtils.openKeyboardImplicit(this.a.Y3());
            }
        }, 300L);
        SearchHotWordView searchHotWordView = (SearchHotWordView) this.b.getValue();
        InterfaceC1229704km interfaceC1229704km = new InterfaceC1229704km() { // from class: X.0vLc
            @Override // X.InterfaceC1229704km
            public final void LIZ(String hotWord) {
                Intrinsics.checkNotNullParameter(hotWord, "hotWord");
                this.LIZ.Y3().setText(new SpannableStringBuilder(hotWord));
                this.LIZ.Y3().setSelection(hotWord.length());
                KeyboardUtils.dismissKeyboard(this.LIZ.Y3());
            }
        };
        searchHotWordView.getClass();
        C1742570vL2.LIZJ("enter_store_search_perf");
        ALambdaS502S0200000_29 aLambdaS502S0200000_29 = new ALambdaS502S0200000_29(searchHotWordView, interfaceC1229704km, 29);
        ArrayList arrayList = (ArrayList) SearchHotWordView.d;
        if (!arrayList.isEmpty()) {
            aLambdaS502S0200000_29.invoke(arrayList);
        } else {
            Observable.create(new ObservableOnSubscribe() { // from class: X.0vJ8
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<List<String>> it) {
                    EmojiSearchHotWordResponse storeSearchHotWords;
                    List<String> hotWords;
                    Intrinsics.checkNotNullParameter(it, "it");
                    ResourcesListAggregationResponse resourcesListAggregationResponseLIZLLL = StoreManager.LIZLLL("HOT_KEYWORD");
                    if (resourcesListAggregationResponseLIZLLL != null && (storeSearchHotWords = resourcesListAggregationResponseLIZLLL.getStoreSearchHotWords()) != null && (hotWords = storeSearchHotWords.getHotWords()) != null) {
                        it.onNext(hotWords);
                    }
                    it.onComplete();
                }
            }).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS893S0100000_9((Function1) aLambdaS502S0200000_29, 157), 49), new AConsumerS116S0100000_29((Function1) AFLambdaS377S0000000_19.get$arr$(314), 49));
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener((View) this.b.getValue(), new ATListenerS640S0100000_34(this, 4));
        Z3().setItemAnimator(null);
        Z3().setLayoutManager(new LinearLayoutManager(this, 1, false));
        RecyclerView recyclerViewZ3 = Z3();
        C1742750vLK c1742750vLK2 = this.d;
        if (c1742750vLK2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchResultAdapter");
            c1742750vLK2 = null;
        }
        recyclerViewZ3.setAdapter(c1742750vLK2);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(Z3(), new ATListenerS640S0100000_34(this, 5));
        C1742750vLK c1742750vLK3 = this.d;
        if (c1742750vLK3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchResultAdapter");
        } else {
            c1742750vLK = c1742750vLK3;
        }
        c1742750vLK.o = new InterfaceC1512505pI() { // from class: X.0vLd
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                C1742900vLZ c1742900vLZ = (C1742900vLZ) this.a.h.getValue();
                String keyWord = this.a.o;
                c1742900vLZ.getClass();
                Intrinsics.checkNotNullParameter(keyWord, "keyWord");
                c1742900vLZ.dl1(keyWord, true);
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(X3(), new ACListenerS40S0100000_2(this, 1959));
        if (TiktokSkinHelper.isNightMode()) {
            X3().setImageResource(R.drawable.im_ic_search_clear_keyword_dark);
        }
        C1474605jB.LIZJ(X3(), X3().getContext().getResources().getString(R.string.__res_0x7f112b12));
        ListViewModel.bl1((ListViewModel) this.h.getValue(), this, C1742960vLf.LIZ(AFLambdaS332S0000000_34.get$arr$(82), new ALambdaS918S0100000_34(this, 27), new ALambdaS971S0100000_34(this, 5)), C1742960vLf.LIZ(new ALambdaS865S0100000_34(this, 126), new ALambdaS918S0100000_34(this, 28), new ALambdaS971S0100000_34(this, 6)), 8);
        EventBusWrapper.register(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), EmojiStoreSearchActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
