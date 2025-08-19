package com.ss.android.ugc.aweme.compliance.protection.widgets.phone_number;

import X.C1261570ipE;
import X.C1458705gc;
import X.C799180VGn;
import X.C818860VxZ;
import X.InterfaceC1453405fl;
import X.InterfaceC1458605gb;
import X.InterfaceC811290VlM;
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
import io.reactivex.functions.Predicate;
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
public final class TeenChooseCountryDialog extends Dialog {
    public final InterfaceC1453405fl chooseListener;
    public final List<CountryCode> countries;

    public void com_ss_android_ugc_aweme_compliance_protection_widgets_phone_number_TeenChooseCountryDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_compliance_protection_widgets_phone_number_TeenChooseCountryDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_protection_widgets_phone_number_TeenChooseCountryDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_compliance_protection_widgets_phone_number_TeenChooseCountryDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_compliance_protection_widgets_phone_number_TeenChooseCountryDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_compliance_protection_widgets_phone_number_TeenChooseCountryDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_compliance_protection_widgets_phone_number_TeenChooseCountryDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_protection_widgets_phone_number_TeenChooseCountryDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_compliance_protection_widgets_phone_number_TeenChooseCountryDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(TeenChooseCountryDialog teenChooseCountryDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(teenChooseCountryDialog, false);
        }
        teenChooseCountryDialog.com_ss_android_ugc_aweme_compliance_protection_widgets_phone_number_TeenChooseCountryDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_compliance_protection_widgets_phone_number_TeenChooseCountryDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(TeenChooseCountryDialog teenChooseCountryDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(teenChooseCountryDialog, true);
        }
        teenChooseCountryDialog.com_ss_android_ugc_aweme_compliance_protection_widgets_phone_number_TeenChooseCountryDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_compliance_protection_widgets_phone_number_TeenChooseCountryDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(TeenChooseCountryDialog teenChooseCountryDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(teenChooseCountryDialog, false);
        }
        teenChooseCountryDialog.com_ss_android_ugc_aweme_compliance_protection_widgets_phone_number_TeenChooseCountryDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d0a79);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(-1));
            window.setLayout(-1, -1);
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        ((RecyclerView) findViewById(R.id.e_n_res_0x7f0a262c)).setLayoutManager(linearLayoutManager);
        C1458705gc c1458705gc = new C1458705gc(this.countries);
        ((RecyclerView) findViewById(R.id.e_n_res_0x7f0a262c)).setAdapter(c1458705gc);
        c1458705gc.c = new InterfaceC1458605gb() { // from class: X.05ga
            @Override // X.InterfaceC1458605gb
            public final void LIZ(CountryCode countryCode) {
                if (countryCode != null) {
                    this.LIZ.chooseListener.LJJLIIIJILLIZJL(countryCode);
                }
                C0X1W.LIZ(this.LIZ);
            }
        };
        ((TeenWaveSideBar) findViewById(R.id.yau)).setOnSelectIndexItemListener(new InterfaceC811290VlM() { // from class: X.0VlK
            @Override // X.InterfaceC811290VlM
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
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.anp), new ACListenerS40S0100000_2(this, 1817));
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"CN", "HK", "MO", "TW"});
        CountryCode countryCode = CountryCode.LJ;
        Flowable flowableFromIterable = Flowable.fromIterable(C799180VGn.LIZ());
        final ALambdaS903S0100000_19 aLambdaS903S0100000_19 = new ALambdaS903S0100000_19(listListOf, (List<String>) 438);
        FlowableFlattenIterable flowableFlattenIterableLJJIIZ = flowableFromIterable.LJIILJJIL(new Predicate(aLambdaS903S0100000_19) { // from class: X.0VlL
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS903S0100000_19, "function");
                this.a = aLambdaS903S0100000_19;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).LJJIIZ(new AComparatorS802S0100000_19((Function2) new ALambdaS956S0100000_19(listListOf, (List<String>) 28), 2));
        Callable callableAsCallable = ArrayListSupplier.asCallable();
        ObjectHelper.LIZIZ(4, "count");
        ObjectHelper.LIZIZ(4, FreeSpaceBox.TYPE);
        ObjectHelper.requireNonNull(callableAsCallable, "bufferSupplier is null");
        new FlowableBuffer(flowableFlattenIterableLJJIIZ, callableAsCallable).LJIIL(new AConsumerS106S0100000_19((Function1) new ALambdaS492S0200000_19(this, c1458705gc, 77), 122)).LJJIIZI();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenChooseCountryDialog(Context context, InterfaceC1453405fl chooseListener) {
        super(context, R.style.__res_0x7f120b3f);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(chooseListener, "chooseListener");
        this.chooseListener = chooseListener;
        this.countries = new ArrayList();
    }
}
