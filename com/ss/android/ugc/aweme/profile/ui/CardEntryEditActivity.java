package com.ss.android.ugc.aweme.profile.ui;

import X.C0BR4;
import X.C0XE4;
import X.C1034180cuT;
import X.C108Q;
import X.C10RI;
import X.C1920070zxK;
import X.C19412110qK;
import X.C2397761Imx;
import X.C820960W2h;
import X.InterfaceC19414310qg;
import X.InterfaceC19416510r2;
import X.InterfaceC820910W2c;
import Y.ASListenerS26S0100000_38;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.cert.TwiceVerifyManager;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.cardentry.CardEntryControlTip;
import com.ss.android.ugc.aweme.profile.cardentry.CardEntryControlTipHelper;
import com.ss.android.ugc.aweme.profile.cardentry.CardEntryManager;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.cardentry.ProfileCardEntryServiceManger;
import com.ss.android.ugc.aweme.profile.model.CardEntiesInfo;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.CardEntryControlsTipsInfo;
import com.ss.android.ugc.aweme.profile.model.CardEntryEditWrapModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.UserPresenter;
import com.ss.android.ugc.aweme.profile.util.CardEntriesMob;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.effectmanager.common.WeakHandler;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.ProfileInfoStruct;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS582S0200000_4;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS975S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes33.dex */
public class CardEntryEditActivity extends C0XE4 implements InterfaceC19414310qg, InterfaceC19416510r2, View.OnClickListener, C108Q, WeakHandler.IHandler {
    public static final /* synthetic */ int k = 0;
    public TextTitleBar a;
    public UserPresenter b;
    public InterfaceC820910W2c c;
    public boolean d;
    public final WeakHandler e;
    public RecyclerView f;
    public C19412110qK g;
    public ItemTouchHelper h;
    public CardEntryManager i;
    public CardEntryControlTipHelper j;

    @Override // X.C0XE4
    public final int getLayout() {
        return R.layout.__res_0x7f0d2a07;
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.C108Q
    public final void onAllUpdateFinish(boolean z) {
    }

    @Override // X.C108Q
    public final void onHitIllegalMsg(String str, boolean z) {
    }

    public CardEntryEditActivity() {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "CardEntryEditActivity_<init>_mHandle");
        this.e = weakHandler;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        CardEntryManager cardEntryManager;
        super.onPause();
        C19412110qK c19412110qK = this.g;
        if (c19412110qK != null && (cardEntryManager = c19412110qK.l) != null) {
            cardEntryManager.LJIIIIZZ(1, false);
        }
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.ui.CardEntryEditActivity", "com_ss_android_ugc_aweme_profile_ui_CardEntryEditActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtil.setStatusBarColor(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.BGPrimary));
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    public final void a4() {
        InterfaceC820910W2c interfaceC820910W2c = this.c;
        UserPresenter userPresenter = null;
        if (interfaceC820910W2c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadingController");
            interfaceC820910W2c = null;
        }
        interfaceC820910W2c.LIZLLL(0L);
        UserPresenter userPresenter2 = this.b;
        if (userPresenter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUserPresenter");
        } else {
            userPresenter = userPresenter2;
        }
        userPresenter.updateCardEntries(Y3(true), Y3(false));
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        if (this.d) {
            ALambdaS869S0100000_38 aLambdaS869S0100000_38 = new ALambdaS869S0100000_38(this, 621);
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(this);
            duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f11772f, new ALambdaS975S0100000_38(this, 24));
            duxAlertDialogBuilder.LJIIIIZZ(R.string.__res_0x7f112572, new ALambdaS582S0200000_4(this, (CardEntryEditActivity) aLambdaS869S0100000_38, (Function0<Unit>) 9));
            duxAlertDialogBuilder.title(R.string.__res_0x7f117069);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuilder.build());
            return;
        }
        super.finish();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        CardEntryManager cardEntryManager;
        C19412110qK c19412110qK = this.g;
        if (c19412110qK != null && (cardEntryManager = c19412110qK.l) != null) {
            cardEntryManager.LIZ();
        }
        UserPresenter userPresenter = this.b;
        if (userPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUserPresenter");
            userPresenter = null;
        }
        userPresenter.bindView(null);
        ImmersionBar.with(this).destroy();
        super.onDestroy();
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        CardEntryControlsTipsInfo cardEntryControlsTipsInfo;
        super.onResume();
        C19412110qK c19412110qK = this.g;
        if (c19412110qK != null) {
            CardEntryManager cardEntryManager = c19412110qK.l;
            if (cardEntryManager != null) {
                cardEntryManager.LJIIIIZZ(1, true);
            }
            c19412110qK.p.LIZ();
        }
        CardEntryControlTipHelper cardEntryControlTipHelper = this.j;
        if (cardEntryControlTipHelper != null && (cardEntryControlsTipsInfo = cardEntryControlTipHelper.LIZIZ.getCardEntryControlsTipsInfo()) != null) {
            String uid = cardEntryControlTipHelper.LIZIZ.getUid();
            if (uid == null) {
                uid = "";
            }
            CardEntryControlTipHelper.LIZ(cardEntryControlsTipsInfo, uid, "show");
        }
    }

    public final void Z3() {
        LinearLayoutManager linearLayoutManager;
        List<CardEntryEditWrapModel> list;
        CardEntry cardEntryLIZ;
        CardEntryManager cardEntryManager;
        boolean z;
        RecyclerView recyclerView = this.f;
        RecyclerView.LayoutManager layoutManager = null;
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        }
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            C19412110qK c19412110qK = this.g;
            if (c19412110qK != null && (list = c19412110qK.b) != null) {
                int i = 0;
                for (CardEntryEditWrapModel cardEntryEditWrapModel : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    CardEntryEditWrapModel cardEntryEditWrapModel2 = cardEntryEditWrapModel;
                    if (cardEntryEditWrapModel2 != null && (cardEntryLIZ = cardEntryEditWrapModel2.LIZ()) != null && (cardEntryManager = this.i) != null) {
                        int i3 = cardEntryLIZ.type;
                        if (iFindFirstVisibleItemPosition <= i && i <= iFindLastVisibleItemPosition) {
                            z = true;
                        } else {
                            z = false;
                        }
                        cardEntryManager.LJII(i3, z);
                    }
                    i = i2;
                }
            }
        }
    }

    @Override // X.InterfaceC19414310qg
    public final void LLLLLLZZ(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        ItemTouchHelper itemTouchHelper = this.h;
        if (itemTouchHelper != null) {
            itemTouchHelper.startDrag(viewHolder);
        }
    }

    @Subscribe
    public final void onRefreshUserEvent(C820960W2h event) {
        Intrinsics.checkNotNullParameter(event, "event");
        AccountProxyService.userService().queryUser(this.e, "CardEntryEditActivity_onRefreshUserEvent");
    }

    @Override // com.ss.android.ugc.effectmanager.common.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Object obj;
        Object obj2 = null;
        if (message != null) {
            obj = message.obj;
        } else {
            obj = null;
        }
        if (obj instanceof Exception) {
            return;
        }
        if (message != null) {
            obj2 = message.obj;
        }
        if (obj2 instanceof User) {
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
            Object obj3 = message.obj;
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.User");
            iAccountUserServiceUserService.updateCurUser((User) obj3, "card_entry_edit_activity_handleMsg");
            Object obj4 = message.obj;
            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.User");
            c4((User) obj4);
        }
        isViewValid();
    }

    public final String Y3(boolean z) {
        ArrayList arrayList = null;
        List<CardEntry> listLLLLJI = null;
        if (z) {
            C19412110qK c19412110qK = this.g;
            if (c19412110qK != null) {
                listLLLLJI = c19412110qK.LLLLJI();
            }
            return C1034180cuT.LIZ(listLLLLJI);
        }
        C19412110qK c19412110qK2 = this.g;
        if (c19412110qK2 != null) {
            arrayList = new ArrayList();
            int i = c19412110qK2.f;
            while (true) {
                i++;
                if (i >= ((ArrayList) c19412110qK2.b).size()) {
                    break;
                }
                CardEntry cardEntryLIZ = ((CardEntryEditWrapModel) ((ArrayList) c19412110qK2.b).get(i)).LIZ();
                if (((CardEntryEditWrapModel) ((ArrayList) c19412110qK2.b).get(i)).LJ() == 2 && cardEntryLIZ != null) {
                    arrayList.add(cardEntryLIZ);
                }
            }
        }
        return C1034180cuT.LIZ(arrayList);
    }

    @Override // X.InterfaceC19416510r2
    public final void k0(boolean z) {
        this.d = z;
        TextTitleBar textTitleBar = null;
        if (z) {
            TextTitleBar textTitleBar2 = this.a;
            if (textTitleBar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCurTitleBar");
                textTitleBar2 = null;
            }
            textTitleBar2.getEndText().setAlpha(1.0f);
            TextTitleBar textTitleBar3 = this.a;
            if (textTitleBar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCurTitleBar");
                textTitleBar3 = null;
            }
            textTitleBar3.getEndText().setEnabled(true);
            TextTitleBar textTitleBar4 = this.a;
            if (textTitleBar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCurTitleBar");
            } else {
                textTitleBar = textTitleBar4;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textTitleBar.getEndText(), this);
            return;
        }
        TextTitleBar textTitleBar5 = this.a;
        if (textTitleBar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCurTitleBar");
            textTitleBar5 = null;
        }
        textTitleBar5.getEndText().setAlpha(0.34f);
        TextTitleBar textTitleBar6 = this.a;
        if (textTitleBar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCurTitleBar");
            textTitleBar6 = null;
        }
        textTitleBar6.getEndText().setEnabled(false);
        TextTitleBar textTitleBar7 = this.a;
        if (textTitleBar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCurTitleBar");
            textTitleBar7 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textTitleBar7.getEndText(), null);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        List<CardEntry> newList;
        List<CardEntry> oldList;
        int i;
        ViewEventTracker.onViewClick(v);
        Intrinsics.checkNotNullParameter(v, "v");
        TextTitleBar textTitleBar = this.a;
        TextTitleBar textTitleBar2 = null;
        if (textTitleBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCurTitleBar");
            textTitleBar = null;
        }
        if (!Intrinsics.areEqual(v, textTitleBar.getStartText())) {
            TextTitleBar textTitleBar3 = this.a;
            if (textTitleBar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCurTitleBar");
                textTitleBar3 = null;
            }
            if (!Intrinsics.areEqual(v, textTitleBar3.getBackBtn())) {
                TextTitleBar textTitleBar4 = this.a;
                if (textTitleBar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCurTitleBar");
                } else {
                    textTitleBar2 = textTitleBar4;
                }
                if (Intrinsics.areEqual(v, textTitleBar2.getEndText())) {
                    C19412110qK c19412110qK = this.g;
                    if (c19412110qK != null) {
                        newList = c19412110qK.LLLLJI();
                    } else {
                        newList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    C19412110qK c19412110qK2 = this.g;
                    if (c19412110qK2 == null || (oldList = c19412110qK2.d) == null) {
                        oldList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    C19412110qK c19412110qK3 = this.g;
                    if (c19412110qK3 != null) {
                        i = c19412110qK3.k;
                    } else {
                        i = 0;
                    }
                    Intrinsics.checkNotNullParameter(newList, "newList");
                    Intrinsics.checkNotNullParameter(oldList, "oldList");
                    C1920070zxK c1920070zxKLIZ = CardEntriesMob.LIZ(newList, oldList);
                    List<CardEntry> list = c1920070zxKLIZ.LIZ;
                    List<CardEntry> list2 = c1920070zxKLIZ.LIZIZ;
                    int size = newList.size();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("show_service_cnt", size);
                    eventMapBuilderNewBuilder.appendParam("show_service_name", CardEntriesMob.LIZJ(newList));
                    eventMapBuilderNewBuilder.appendParam("show_service_id", CardEntriesMob.LIZIZ(newList));
                    eventMapBuilderNewBuilder.appendParam("change_cnt", size - oldList.size());
                    eventMapBuilderNewBuilder.appendParam("if_change_order", i);
                    eventMapBuilderNewBuilder.appendParam("add_service_name", CardEntriesMob.LIZJ(list));
                    eventMapBuilderNewBuilder.appendParam("delete_service_name", CardEntriesMob.LIZJ(list2));
                    eventMapBuilderNewBuilder.appendParam("before_service_name", CardEntriesMob.LIZJ(oldList));
                    eventMapBuilderNewBuilder.appendParam("before_service_id", CardEntriesMob.LIZIZ(oldList));
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("click_save_expand_service_edit", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.util.CardEntriesMob", "com.ss.android.ugc.aweme.profile.util.CardEntriesMob", "mobServiceClickSave", "(Ljava/util/List;Ljava/util/List;I)V", "0");
                    a4();
                    return;
                }
                return;
            }
        }
        finish();
    }

    public final void c4(User user) {
        List<CardEntry> list;
        List<Integer> list2;
        CardEntiesInfo cardEntiesInfo = user.cardEntriesInfo;
        ArrayList arrayList = null;
        if (cardEntiesInfo != null) {
            list = cardEntiesInfo.cardEntries;
            list2 = cardEntiesInfo.displayCardIds;
        } else {
            list = null;
            list2 = null;
        }
        List<CardEntry> listLIZJ = C10RI.LIZJ(list, list2);
        List<CardEntry> listLIZLLL = C10RI.LIZLLL(list, list2);
        if (listLIZLLL == null) {
            listLIZLLL = CollectionsKt__CollectionsKt.emptyList();
        }
        if (!C10RI.LJIILJJIL(list)) {
            arrayList = new ArrayList();
            Intrinsics.checkNotNull(list);
            for (CardEntry cardEntry : list) {
                int i = cardEntry.type;
                if (i != 120 && (i != 124 || SchoolService.INSTANCE.LIZLLL().LIZLLL())) {
                    arrayList.add(Integer.valueOf(cardEntry.type));
                }
            }
        }
        C19412110qK c19412110qK = this.g;
        if (c19412110qK != null) {
            c19412110qK.a = arrayList;
            c19412110qK.f3960m = listLIZJ;
            c19412110qK.n = listLIZLLL;
            c19412110qK.b = new ArrayList();
            List<CardEntry> list3 = c19412110qK.f3960m;
            List<CardEntry> list4 = c19412110qK.n;
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            c19412110qK.g = new CardEntryEditWrapModel(appContextManager.getApplicationContext().getString(R.string.__res_0x7f116e68), 3);
            c19412110qK.h = new CardEntryEditWrapModel("", 3);
            c19412110qK.e = ((ArrayList) c19412110qK.b).size();
            ((ArrayList) c19412110qK.b).add(new CardEntryEditWrapModel(appContextManager.getApplicationContext().getString(R.string.__res_0x7f116e65), 4));
            if (list3 != null) {
                for (int i2 = 0; i2 < list3.size(); i2++) {
                    ((ArrayList) c19412110qK.b).add(new CardEntryEditWrapModel(list3.get(i2), 1, i2, list3.size()));
                }
            }
            if (((ArrayList) c19412110qK.b).size() - 1 == c19412110qK.e) {
                ((ArrayList) c19412110qK.b).add(c19412110qK.g);
            }
            c19412110qK.f = ((ArrayList) c19412110qK.b).size();
            ((ArrayList) c19412110qK.b).add(new CardEntryEditWrapModel(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f116fd7), 4));
            if (list4 != null) {
                for (int i3 = 0; i3 < list4.size(); i3++) {
                    ((ArrayList) c19412110qK.b).add(new CardEntryEditWrapModel(list4.get(i3), 2, i3, list4.size()));
                }
            }
            if (((ArrayList) c19412110qK.b).size() - 1 == c19412110qK.f) {
                ((ArrayList) c19412110qK.b).add(c19412110qK.h);
            }
            c19412110qK.c = new ArrayList(c19412110qK.b);
            c19412110qK.d = new ArrayList(c19412110qK.LLLLJI());
            c19412110qK.k = 0;
            c19412110qK.notifyDataSetChanged();
        }
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ProfileInfoStruct profileInfoStruct;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        getIntent().getStringExtra("enter_method");
        User curUser = AccountProxyService.userService().getCurUser();
        Intrinsics.checkNotNullExpressionValue(curUser, "getCurUser(...)");
        CardEntryManager cardEntryManager = new CardEntryManager(new IProfileCardEntryView.CardAppearance(IProfileCardEntryView.CardAppearance.CardShowingPage.CARD_ENTRY_PAGE, IProfileCardEntryView.CardAppearance.CardShowingArea.SERVICE_EDIT, IProfileCardEntryView.CardAppearance.CardShowingStyle.STYLE_A));
        cardEntryManager.LJIIJ(curUser);
        this.i = cardEntryManager;
        C19412110qK c19412110qK = new C19412110qK(cardEntryManager);
        this.g = c19412110qK;
        c19412110qK.o = this;
        c19412110qK.j = this;
        c19412110qK.i = this;
        View viewFindViewById = findViewById(R.id.title_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TextTitleBar textTitleBar = (TextTitleBar) viewFindViewById;
        this.a = textTitleBar;
        InterfaceC820910W2c interfaceC820910W2c = null;
        if (textTitleBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCurTitleBar");
            textTitleBar = null;
        }
        textTitleBar.getTitleView().setText(getString(R.string.__res_0x7f116e77));
        TextTitleBar textTitleBar2 = this.a;
        if (textTitleBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCurTitleBar");
            textTitleBar2 = null;
        }
        textTitleBar2.getStartText().setText(getString(R.string.__res_0x7f110cca));
        TextTitleBar textTitleBar3 = this.a;
        if (textTitleBar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCurTitleBar");
            textTitleBar3 = null;
        }
        DmtTextView endText = textTitleBar3.getEndText();
        Context context = endText.getContext();
        Intrinsics.checkNotNull(context);
        endText.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06103a));
        endText.setText(getString(R.string.__res_0x7f11772f));
        TextTitleBar textTitleBar4 = this.a;
        if (textTitleBar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCurTitleBar");
            textTitleBar4 = null;
        }
        textTitleBar4.getBackBtn().setVisibility(8);
        TextTitleBar textTitleBar5 = this.a;
        if (textTitleBar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCurTitleBar");
            textTitleBar5 = null;
        }
        int size = 0;
        textTitleBar5.getStartText().setVisibility(0);
        TextTitleBar textTitleBar6 = this.a;
        if (textTitleBar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCurTitleBar");
            textTitleBar6 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textTitleBar6.getStartText(), this);
        TextTitleBar textTitleBar7 = this.a;
        if (textTitleBar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCurTitleBar");
            textTitleBar7 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textTitleBar7.getBackBtn(), this);
        k0(false);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.hgf);
        this.f = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new WrapLinearLayoutManager() { // from class: com.ss.android.ugc.aweme.profile.ui.CardEntryEditActivity$initFunctionArea$1$1
                {
                    super(this.b);
                }

                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final void onLayoutCompleted(RecyclerView.State state) {
                    super.onLayoutCompleted(state);
                    this.b.Z3();
                }
            });
            recyclerView.addOnScrollListener(new ASListenerS26S0100000_38(this, 13));
            ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new C0BR4() { // from class: X.0BR3
                @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
                public final boolean isItemViewSwipeEnabled() {
                    return false;
                }

                @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
                public final boolean isLongPressDragEnabled() {
                    return false;
                }

                @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
                public final void onSwiped(RecyclerView.ViewHolder viewHolder, int i) {
                }

                @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
                public final int getMovementFlags(RecyclerView recyclerView2, RecyclerView.ViewHolder viewHolder) {
                    return ItemTouchHelper.Callback.makeMovementFlags(3, 0);
                }

                @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
                public final boolean canDropOver(RecyclerView recyclerView2, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
                    if (viewHolder.getItemViewType() == viewHolder2.getItemViewType()) {
                        return true;
                    }
                    return false;
                }

                @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
                public final void onChildDraw(Canvas canvas, RecyclerView recyclerView2, RecyclerView.ViewHolder viewHolder, float f, float f2, int i, boolean z) {
                    int[] iArr = new int[2];
                    int[] iArr2 = new int[2];
                    Rect rect = new Rect();
                    Rect rect2 = new Rect();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(recyclerView2, iArr);
                    int i2 = iArr[1];
                    rect.top = i2;
                    rect.bottom = (i2 + recyclerView2.getMeasuredHeight()) - recyclerView2.getPaddingBottom();
                    viewHolder.itemView.setTranslationX(0.0f);
                    viewHolder.itemView.setTranslationY(0.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewHolder.itemView, iArr2);
                    int i3 = iArr2[1];
                    rect2.top = i3;
                    rect2.bottom = i3 + viewHolder.itemView.getMeasuredHeight();
                    if (rect2.top + f2 < rect.top) {
                        f2 = Math.max(f2, r1 - r3);
                    }
                    if (rect2.bottom + f2 > rect.bottom) {
                        f2 = Math.min(f2, r1 - r3);
                    }
                    super.onChildDraw(canvas, recyclerView2, viewHolder, f, f2, i, z);
                }
            });
            this.h = itemTouchHelper;
            itemTouchHelper.attachToRecyclerView(recyclerView);
        }
        RecyclerView recyclerView2 = this.f;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.g);
        }
        CardEntryControlTip cardEntryControlTip = (CardEntryControlTip) findViewById(R.id.uv8);
        if (cardEntryControlTip != null) {
            User curUser2 = AccountProxyService.userService().getCurUser();
            Intrinsics.checkNotNullExpressionValue(curUser2, "getCurUser(...)");
            CardEntryControlTipHelper cardEntryControlTipHelper = new CardEntryControlTipHelper(cardEntryControlTip, curUser2);
            this.j = cardEntryControlTipHelper;
            cardEntryControlTipHelper.LIZIZ();
        }
        if (curUser.cardEntriesInfo != null || ((profileInfoStruct = curUser.getProfileInfoStruct()) != null && profileInfoStruct.getServiceCardInfo() != null)) {
            c4(curUser);
            ProfileCardEntryServiceManger.LJFF().getClass();
            List listLIZJ = ProfileCardEntryServiceManger.LIZJ(curUser);
            if (listLIZJ != null) {
                size = ((ArrayList) listLIZJ).size();
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("show_service_cnt", size);
            eventMapBuilderNewBuilder.appendParam("show_service_name", CardEntriesMob.LIZJ(listLIZJ));
            eventMapBuilderNewBuilder.appendParam("show_service_id", CardEntriesMob.LIZIZ(listLIZJ));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_expand_service_edit_page", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.util.CardEntriesMob", "com.ss.android.ugc.aweme.profile.util.CardEntriesMob", "mobEnterEditServicePage", "(Ljava/util/List;)V", "0");
        }
        UserPresenter userPresenter = new UserPresenter();
        this.b = userPresenter;
        userPresenter.bindView(this);
        InterfaceC820910W2c loadingController = C2397761Imx.LIZIZ.getLoadingController();
        this.c = loadingController;
        if (loadingController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadingController");
        } else {
            interfaceC820910W2c = loadingController;
        }
        interfaceC820910W2c.LIZIZ(this);
    }

    @Override // X.C108Q
    public final void onUserUpdateFailed(Exception exc, int i) {
        InterfaceC820910W2c interfaceC820910W2c = this.c;
        if (interfaceC820910W2c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadingController");
            interfaceC820910W2c = null;
        }
        interfaceC820910W2c.LIZ();
        if (exc == null) {
            DuxToast.showText(this, R.string.__res_0x7f1170f7);
            return;
        }
        if (exc instanceof ApiServerException) {
            if (!TwiceVerifyManager.LIZIZ().LIZ(this, exc, new SingleObserver<String>() { // from class: X.07w0
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    DuxToast.showText(this.a, R.string.__res_0x7f11774b);
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(String t2) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                    DuxToast.showText(this.a, R.string.__res_0x7f1170e7);
                }
            })) {
                ApiServerException apiServerException = (ApiServerException) exc;
                String errorMsg = apiServerException.getErrorMsg();
                if (errorMsg != null && errorMsg.length() != 0) {
                    DuxToast.showText(this, apiServerException.getErrorMsg());
                    return;
                } else {
                    DuxToast.showText(this, R.string.__res_0x7f1170f7);
                    return;
                }
            }
            return;
        }
        DuxToast.showText(this, R.string.__res_0x7f1170f7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List<java.lang.Integer>] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.ArrayList] */
    @Override // X.C108Q
    public final void onUserInfoReviewResult(int i, User user, String toast, boolean z, int i2) throws Throwable {
        ?? EmptyList;
        List<CardEntry> listLLLLJI;
        Intrinsics.checkNotNullParameter(toast, "toast");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("succ_save_expand_service_edit", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.profile.util.CardEntriesMob", "com.ss.android.ugc.aweme.profile.util.CardEntriesMob", "mobSaveServiceEditSuccess", "()V", "0");
        Drawable drawable = ContextCompat.getDrawable(this, R.drawable.__res_0x7f082b8f);
        if (drawable != null) {
            DrawableCompat.wrap(drawable);
            drawable.mutate();
            DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f060096));
            DuxToast.showToast(this, getString(R.string.__res_0x7f11776e), drawable);
        }
        User curUser = AccountProxyService.userService().getCurUser();
        Intrinsics.checkNotNullExpressionValue(curUser, "getCurUser(...)");
        CardEntiesInfo cardEntiesInfo = curUser.cardEntriesInfo;
        if (cardEntiesInfo != null) {
            C19412110qK c19412110qK = this.g;
            if (c19412110qK != null && (listLLLLJI = c19412110qK.LLLLJI()) != null) {
                EmptyList = new ArrayList();
                Iterator<CardEntry> it = listLLLLJI.iterator();
                while (it.hasNext()) {
                    EmptyList.add(Integer.valueOf(it.next().type));
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            cardEntiesInfo.displayCardIds = EmptyList;
        }
        c4(curUser);
        AccountProxyService.userService().updateCurUser(curUser, "card_entry_edit_activity_onUserInfoReviewResult");
        this.d = false;
        new ALambdaS869S0100000_38(this, 622).invoke();
    }
}
