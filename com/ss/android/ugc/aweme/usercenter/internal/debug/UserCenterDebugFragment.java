package com.ss.android.ugc.aweme.usercenter.internal.debug;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.dux.sheet.DuxActionSheet;
import com.bytedance.dux.titlebar.DuxButtonTitleBar;
import com.bytedance.dux.titlebar.listener.OnTitleBarClickListener;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.usercenter.internal.debug.UserCenterDebugFragment;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes54.dex */
public final class UserCenterDebugFragment extends Fragment implements SceneInterface {
    public UCTable c = UCTable.FRIEND;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/usercenter/internal/debug/UserCenterDebugFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "UserCenterDebugFragment";
    }

    public final void uV(UCTable uCTable) {
        UserCenterTableDataFragment userCenterTableDataFragment = new UserCenterTableDataFragment();
        Intrinsics.checkNotNullParameter(uCTable, "<set-?>");
        userCenterTableDataFragment.c = uCTable;
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id.i76, userCenterTableDataFragment);
        fragmentTransactionBeginTransaction.commit();
    }

    public final void vV(Function1<? super UCTable, Boolean> function1) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new UserCenterDebugFragment$clear$1(function1, this, null), 2, null);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        ArrayAdapter arrayAdapter;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ck__res_0x7f0a1556);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS892S0100000_8(this, 393));
        }
        DuxButtonTitleBar duxButtonTitleBar = (DuxButtonTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vv7);
        if (duxButtonTitleBar != null) {
            duxButtonTitleBar.setOnTitleBarClickListener(new OnTitleBarClickListener() { // from class: X.05hI
                @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
                public final void onBackClick(View view2) {
                    this.a.requireActivity().onBackPressed();
                }

                @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
                public final void onEndBtnClick(View view2) {
                    UserCenterDebugFragment userCenterDebugFragment = this.a;
                    userCenterDebugFragment.getClass();
                    DuxActionSheet.Companion companion = DuxActionSheet.Companion;
                    DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
                    duxActionSheetBuilder.LIZ = "选择操作";
                    duxActionSheetBuilder.LIZIZ = "";
                    duxActionSheetBuilder.addAction("清空-所有数据", null, new ALambdaS939S0100000_2(userCenterDebugFragment, 77));
                    duxActionSheetBuilder.addAction("清空-混链数据", null, new ALambdaS939S0100000_2(userCenterDebugFragment, 78));
                    duxActionSheetBuilder.addAction("清空-非混链数据", null, new ALambdaS939S0100000_2(userCenterDebugFragment, 79));
                    duxActionSheetBuilder.addAction("删除数据库文件", null, new ALambdaS939S0100000_2(userCenterDebugFragment, 80));
                    duxActionSheetBuilder.addAction("加解密工具", null, new ALambdaS939S0100000_2(userCenterDebugFragment, 81));
                    duxActionSheetBuilder.build().show(userCenterDebugFragment.getChildFragmentManager(), (String) null);
                }
            });
        }
        UCTable[] uCTableArrValues = UCTable.values();
        final ArrayList arrayList = new ArrayList(uCTableArrValues.length);
        for (UCTable uCTable : uCTableArrValues) {
            arrayList.add(uCTable.getIdlTableName());
        }
        Spinner spinner = (Spinner) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zwp);
        Context context = getContext();
        if (context != null) {
            arrayAdapter = new ArrayAdapter(context, R.layout.__res_0x7f0d2cd5, arrayList);
        } else {
            arrayAdapter = null;
        }
        spinner.setAdapter((SpinnerAdapter) arrayAdapter);
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: X.0EoF
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public final void onNothingSelected(AdapterView<?> adapterView) {
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public final void onItemSelected(AdapterView<?> adapterView, View view2, int i, long j) {
                C376460Eif c376460Eif = UCTable.Companion;
                String str = (String) CollectionsKt___CollectionsKt.getOrNull(arrayList, i);
                if (str == null) {
                    str = "";
                }
                c376460Eif.getClass();
                UCTable uCTableLIZIZ = C376460Eif.LIZIZ(str);
                if (uCTableLIZIZ != null) {
                    UserCenterDebugFragment userCenterDebugFragment = this;
                    userCenterDebugFragment.c = uCTableLIZIZ;
                    userCenterDebugFragment.uV(uCTableLIZIZ);
                }
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2cb1, viewGroup, false);
    }
}
