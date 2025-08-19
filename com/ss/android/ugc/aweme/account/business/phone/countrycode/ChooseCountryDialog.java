package com.ss.android.ugc.aweme.account.business.phone.countrycode;

import X.C0VV5;
import X.C1261570ipE;
import X.C1461305h2;
import X.C799180VGn;
import X.C811250VlI;
import X.C818860VxZ;
import X.InterfaceC1461505h4;
import X.InterfaceC811260VlJ;
import Y.AActionS203S0300000_19;
import Y.ACListenerS40S0100000_2;
import Y.AComparatorS802S0100000_19;
import Y.AConsumerS106S0100000_19;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.coremedia.iso.boxes.FreeSpaceBox;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.model.CountryCode;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import io.reactivex.Flowable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.flowable.FlowableBuffer;
import io.reactivex.internal.operators.flowable.FlowableFlattenIterable;
import io.reactivex.internal.util.ArrayListSupplier;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS956S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ChooseCountryDialog extends Dialog {
    public final C0VV5 chooseListener;
    public List<CountryCode> countries;
    public final List<String> priorityCountries;

    public void com_ss_android_ugc_aweme_account_business_phone_countrycode_ChooseCountryDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_account_business_phone_countrycode_ChooseCountryDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_phone_countrycode_ChooseCountryDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_account_business_phone_countrycode_ChooseCountryDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_account_business_phone_countrycode_ChooseCountryDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_account_business_phone_countrycode_ChooseCountryDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_account_business_phone_countrycode_ChooseCountryDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_phone_countrycode_ChooseCountryDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_account_business_phone_countrycode_ChooseCountryDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(ChooseCountryDialog chooseCountryDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(chooseCountryDialog, false);
        }
        chooseCountryDialog.com_ss_android_ugc_aweme_account_business_phone_countrycode_ChooseCountryDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_account_business_phone_countrycode_ChooseCountryDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(ChooseCountryDialog chooseCountryDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(chooseCountryDialog, true);
        }
        chooseCountryDialog.com_ss_android_ugc_aweme_account_business_phone_countrycode_ChooseCountryDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_account_business_phone_countrycode_ChooseCountryDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(ChooseCountryDialog chooseCountryDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(chooseCountryDialog, false);
        }
        chooseCountryDialog.com_ss_android_ugc_aweme_account_business_phone_countrycode_ChooseCountryDialog__onStop$___twin___();
    }

    private final void addCountriesByDefault(C1461305h2 c1461305h2) {
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"CN", "HK", "MO", "TW"});
        CountryCode countryCode = CountryCode.LJ;
        FlowableFlattenIterable flowableFlattenIterableLJJIIZ = Flowable.fromIterable(C799180VGn.LIZ()).LJIILJJIL(new C811250VlI(new ALambdaS903S0100000_19(listListOf, (List<String>) 193))).LJJIIZ(new AComparatorS802S0100000_19((Function2) new ALambdaS956S0100000_19(listListOf, (List<String>) 16), 1));
        Callable callableAsCallable = ArrayListSupplier.asCallable();
        ObjectHelper.LIZIZ(4, "count");
        ObjectHelper.LIZIZ(4, FreeSpaceBox.TYPE);
        ObjectHelper.requireNonNull(callableAsCallable, "bufferSupplier is null");
        new FlowableBuffer(flowableFlattenIterableLJJIIZ, callableAsCallable).LJIIL(new AConsumerS106S0100000_19((Function1) new ALambdaS492S0200000_19(this, c1461305h2, 40), 59)).LJJIIZI();
    }

    private final void addCountriesByPriority(C1461305h2 c1461305h2) {
        List<String> listListOf = this.priorityCountries;
        if (listListOf == null) {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"CN", "HK", "MO", "TW"});
        }
        ArrayList arrayList = new ArrayList();
        CountryCode countryCode = CountryCode.LJ;
        Flowable.fromIterable(C799180VGn.LIZ()).LJIILJJIL(new C811250VlI(new ALambdaS903S0100000_19(listListOf, (List<String>) 194))).LJJIIZ(new AComparatorS802S0100000_19((Function2) new ALambdaS956S0100000_19(listListOf, (List<String>) 17), 1)).LJIIL(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(arrayList, (List<String>) 195), 59)).LJIIJ(new AActionS203S0300000_19(this, arrayList, c1461305h2, 0)).LJJIIZI();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d038f);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setLayout(-1, -1);
            window.setWindowAnimations(R.style.__res_0x7f120623);
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        ((RecyclerView) findViewById(R.id.e_n_res_0x7f0a262c)).setLayoutManager(linearLayoutManager);
        C1461305h2 c1461305h2 = new C1461305h2(this.countries);
        ((RecyclerView) findViewById(R.id.e_n_res_0x7f0a262c)).setAdapter(c1461305h2);
        c1461305h2.c = new InterfaceC1461505h4() { // from class: X.0VV6
            @Override // X.InterfaceC1461505h4
            public final void LIZ(CountryCode countryCode) {
                this.LIZ.chooseListener.LJJLIIIJILLIZJL(countryCode);
                C0X1W.LIZ(this.LIZ);
            }
        };
        ((WaveSideBar) findViewById(R.id.yau)).setOnSelectIndexItemListener(new InterfaceC811260VlJ() { // from class: X.0VlH
            @Override // X.InterfaceC811260VlJ
            public final void LIZ(String str) {
                int size = this.LIZ.countries.size();
                for (int i = 0; i < size; i++) {
                    if (TextUtils.equals(this.LIZ.countries.get(i).LIZIZ, str)) {
                        RecyclerView.LayoutManager layoutManager = ((RecyclerView) this.LIZ.findViewById(R.id.e_n_res_0x7f0a262c)).getLayoutManager();
                        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                        ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(i, 0);
                        return;
                    }
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.anp), new ACListenerS40S0100000_2(this, 1278));
        List<String> list = this.priorityCountries;
        if (list != null && !list.isEmpty()) {
            addCountriesByPriority(c1461305h2);
        } else {
            addCountriesByDefault(c1461305h2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChooseCountryDialog(Context context, List<String> list, C0VV5 chooseListener) {
        super(context, R.style.__res_0x7f12062c);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(chooseListener, "chooseListener");
        this.priorityCountries = list;
        this.chooseListener = chooseListener;
        this.countries = new ArrayList();
    }
}
