package com.ss.android.ugc.aweme.openplatform.cardmanagement;

import X.C0BOG;
import X.C0LHO;
import X.C0LIP;
import X.C1EJK;
import X.C1EJL;
import X.C1EJQ;
import X.C290550BKg;
import X.C535900KtF;
import X.C544510LHa;
import X.C544600LHj;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.dialog.alert.StyleController;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.ui.MaxHeightScrollView;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.openplatform.cardmanagement.ProductionViewModel;
import com.ss.android.ugc.aweme.openplatform.cardmanagement.model.OpenVideoListModel;
import com.ss.android.ugc.aweme.openplatform.cardmanagement.model.SelectSource;
import com.ss.android.ugc.aweme.openplatform.manager.OpenLocalDataManager;
import com.ss.android.ugc.aweme.openplatform.network.OpenPlatformApi;
import com.ss.android.ugc.aweme.openplatform.network.OpenUserApi;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class ProductionViewModel extends ViewModel implements C1EJQ {
    public static final /* synthetic */ int v = 0;
    public final Bundle a;
    public final String b;
    public C544600LHj c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final WeakReference<FragmentActivity> h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Boolean> f11473m;
    public final Lazy n;
    public final MutableLiveData<List<C0BOG>> o;
    public final MutableLiveData<List<C0BOG>> p;
    public final MutableLiveData<List<C0BOG>> q;
    public final Lazy r;
    public final MutableLiveData<Integer> s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<C1EJK> f11474t;
    public C0LIP u;

    public final OpenVideoListModel Yk1() {
        return (OpenVideoListModel) this.r.getValue();
    }

    public final C290550BKg al1() {
        return (C290550BKg) this.i.getValue();
    }

    public final int Zk1() {
        Integer value = this.s.getValue();
        if (value != null) {
            value.intValue();
            List<C0BOG> list = Yk1().f;
            Integer value2 = this.s.getValue();
            Intrinsics.checkNotNull(value2);
            C0BOG c0bog = (C0BOG) CollectionsKt___CollectionsKt.getOrNull(list, value2.intValue());
            if (c0bog == null) {
                return -1;
            }
            Iterator<C0BOG> it = al1().LIZIZ.iterator();
            int i = 0;
            while (it.hasNext()) {
                C0BOG next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (Intrinsics.areEqual(next.LIZ(), c0bog.LIZ())) {
                    return i;
                }
                i = i2;
            }
        }
        return -1;
    }

    @Override // X.C1EJQ
    public final void zL(C1EJL data) {
        Intrinsics.checkNotNullParameter(data, "data");
        C535900KtF.LIZ(this.b, "onLoadMoreResult");
    }

    public final void dl1(C544510LHa c544510LHa) {
        String str;
        int i;
        C544600LHj c544600LHj = this.c;
        if (c544600LHj != null) {
            str = c544600LHj.LIZ;
        } else {
            str = null;
        }
        c544510LHa.LIZ = str;
        if (c544600LHj != null) {
            i = c544600LHj.LIZIZ;
        } else {
            i = 0;
        }
        c544510LHa.LIZIZ = i;
        C0LIP c0lip = this.u;
        if (c0lip != null) {
            c0lip.F1(c544600LHj, c544510LHa);
        }
    }

    public final void fl1(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(activity);
        duxAlertDialogBuilder.title("确认是否保存");
        duxAlertDialogBuilder.message(this.l);
        DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, "取消", new DialogInterface.OnClickListener() { // from class: com.ss.android.ugc.aweme.openplatform.cardmanagement.ProductionViewModel$showSaveDialog$duxAlertDialog$1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
                this.a.bl1("dysdk_video_manage_popup_click", AFLambdaS387S0000000_29.get$arr$(157));
            }
        }, (ButtonStyleController.TextColorType) null, 4, (Object) null);
        DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, "确认保存", new DialogInterface.OnClickListener() { // from class: com.ss.android.ugc.aweme.openplatform.cardmanagement.ProductionViewModel$showSaveDialog$duxAlertDialog$2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) throws Throwable {
                dialogInterface.dismiss();
                this.a.bl1("dysdk_video_manage_popup_click", AFLambdaS387S0000000_29.get$arr$(158));
                final ProductionViewModel productionViewModel = this.a;
                productionViewModel.getClass();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("card_type", productionViewModel.g.getValue());
                JSONArray jSONArray = new JSONArray();
                Iterator<C0BOG> it = productionViewModel.al1().LIZIZ.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    C0BOG next = it.next();
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    String strLIZ = next.LIZ();
                    if (strLIZ == null) {
                        strLIZ = "";
                    }
                    jSONObject2.putOpt("item_id", strLIZ);
                    jSONObject2.putOpt("order", Integer.valueOf(i2));
                    jSONArray.put(jSONObject2);
                    i2 = i3;
                }
                jSONObject.put("video_selections", jSONArray);
                jSONObject.put("client_key", productionViewModel.j.getValue());
                RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                OpenUserApi.LIZ.getClass();
                Object objCreate = OpenPlatformApi.LIZIZ.create(OpenUserApi.class);
                Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                Intrinsics.checkNotNull(requestBodyCreate);
                ((OpenUserApi) objCreate).setCardCustomVideo(requestBodyCreate).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<C1EJK>() { // from class: X.1EJM
                    @Override // io.reactivex.SingleObserver
                    public final void onSubscribe(Disposable d) {
                        Intrinsics.checkNotNullParameter(d, "d");
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onSuccess(C1EJK t2) {
                        Intrinsics.checkNotNullParameter(t2, "t");
                        productionViewModel.f11474t.postValue(t2);
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onError(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        MutableLiveData<C1EJK> mutableLiveData = productionViewModel.f11474t;
                        C1EJK c1ejk = new C1EJK();
                        c1ejk.LIZLLL();
                        c1ejk.LIZJ();
                        mutableLiveData.postValue(c1ejk);
                        ALog.e(productionViewModel.b, e);
                    }
                });
            }
        }, (ButtonStyleController.TextColorType) null, 4, (Object) null);
        DuxAlertDialog duxAlertDialogLIZ = duxAlertDialogBuilder.LIZ();
        duxAlertDialogLIZ.setCancelable(false);
        duxAlertDialogLIZ.setCanceledOnTouchOutside(false);
        if (!activity.isFinishing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogLIZ);
        }
        bl1("dysdk_video_manage_popup_show", null);
    }

    @Override // X.C1EJQ
    public final void xV0(final C1EJL data) {
        final FragmentActivity fragmentActivity;
        String strLJIIIIZZ;
        String strLJIIIZ;
        Intrinsics.checkNotNullParameter(data, "data");
        C535900KtF.LIZ(this.b, "onRefreshResult");
        if (data.LJIIJJI() && (strLJIIIIZZ = data.LJIIIIZZ()) != null && strLJIIIIZZ.length() > 0 && (strLJIIIZ = data.LJIIIZ()) != null && strLJIIIZ.length() > 0) {
            final FragmentActivity fragmentActivity2 = this.h.get();
            if (fragmentActivity2 != null) {
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1DVZ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        final ProductionViewModel productionViewModel = this.a;
                        FragmentActivity fragmentActivity3 = fragmentActivity2;
                        String strLJIIIZ2 = data.LJIIIZ();
                        Intrinsics.checkNotNull(strLJIIIZ2);
                        final String strLJIIIIZZ2 = data.LJIIIIZZ();
                        Intrinsics.checkNotNull(strLJIIIIZZ2);
                        final boolean zLJIIJ = data.LJIIJ();
                        productionViewModel.getClass();
                        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(fragmentActivity3);
                        duxAlertDialogBuilder.title(strLJIIIZ2);
                        duxAlertDialogBuilder.message(strLJIIIIZZ2);
                        DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, "知道了", new DialogInterface.OnClickListener() { // from class: X.0LIQ
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i) {
                                dialogInterface.dismiss();
                                if (zLJIIJ) {
                                    productionViewModel.cl1(21002, strLJIIIIZZ2);
                                } else {
                                    productionViewModel.cl1(20013, "Sharing canceled");
                                }
                            }
                        }, (ButtonStyleController.TextColorType) null, 4, (Object) null);
                        DuxAlertDialog duxAlertDialogLIZ = duxAlertDialogBuilder.LIZ();
                        duxAlertDialogLIZ.setCancelable(false);
                        duxAlertDialogLIZ.setCanceledOnTouchOutside(false);
                        if (!fragmentActivity3.isFinishing()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogLIZ);
                        }
                    }
                });
                return;
            }
            return;
        }
        if (data.LIZJ() == 0 && !OpenLocalDataManager.LIZ().getBoolean("card_has_show_explanation_dialog", false) && (fragmentActivity = this.h.get()) != null) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.05iK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ProductionViewModel productionViewModel = this.a;
                    FragmentActivity fragmentActivity3 = fragmentActivity;
                    Integer numValueOf = Integer.valueOf(R.style.__res_0x7f1209b2);
                    productionViewModel.getClass();
                    ProductionViewModel.el1(fragmentActivity3, numValueOf);
                }
            });
        }
    }

    @Override // X.C1EJQ
    public final void ia1(C1EJL data) {
        Intrinsics.checkNotNullParameter(data, "data");
        C535900KtF.LJ(this.b, "onDataResponse");
        if (data.LIZJ() == 0) {
            al1().LIZ = data.LJI();
            String strLJIIIIZZ = data.LJIIIIZZ();
            if (strLJIIIIZZ != null && strLJIIIIZZ.length() > 0) {
                String strLJIIIIZZ2 = data.LJIIIIZZ();
                Intrinsics.checkNotNull(strLJIIIIZZ2);
                this.l = strLJIIIIZZ2;
            }
            if (data.LIZ() != null) {
                this.f11473m.postValue(data.LIZ());
            }
        }
        ArrayList arrayList = new ArrayList();
        List<C0BOG> value = this.p.getValue();
        if (value != null) {
            arrayList.addAll(value);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (true) {
            String str = "";
            if (!it.hasNext()) {
                break;
            }
            String strLIZ = ((C0BOG) it.next()).LIZ();
            if (strLIZ != null) {
                str = strLIZ;
            }
            arrayList2.add(str);
        }
        linkedHashSet.addAll(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        List<C0BOG> value2 = this.q.getValue();
        if (value2 != null) {
            arrayList3.addAll(value2);
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            String strLIZ2 = ((C0BOG) it2.next()).LIZ();
            if (strLIZ2 == null) {
                strLIZ2 = "";
            }
            arrayList4.add(strLIZ2);
        }
        linkedHashSet2.addAll(arrayList4);
        ArrayList arrayList5 = new ArrayList();
        List<C0BOG> value3 = this.o.getValue();
        if (value3 != null) {
            arrayList5.addAll(value3);
        }
        List<C0BOG> listLJII = data.LJII();
        if (listLJII != null) {
            for (C0BOG c0bog : listLJII) {
                String strLIZ3 = c0bog.LIZ();
                if (strLIZ3 == null) {
                    strLIZ3 = "";
                }
                if (!linkedHashSet.contains(strLIZ3)) {
                    String strLIZ4 = c0bog.LIZ();
                    if (strLIZ4 == null) {
                        strLIZ4 = "";
                    }
                    linkedHashSet.add(strLIZ4);
                    c0bog.LJIILL = 0;
                    arrayList.add(c0bog);
                    arrayList5.add(c0bog);
                }
            }
        }
        List<C0BOG> listLIZLLL = data.LIZLLL();
        if (listLIZLLL != null) {
            for (C0BOG c0bog2 : listLIZLLL) {
                String strLIZ5 = c0bog2.LIZ();
                if (strLIZ5 == null) {
                    strLIZ5 = "";
                }
                if (!linkedHashSet2.contains(strLIZ5)) {
                    String strLIZ6 = c0bog2.LIZ();
                    if (strLIZ6 == null) {
                        strLIZ6 = "";
                    }
                    linkedHashSet2.add(strLIZ6);
                    c0bog2.LJIILL = 1;
                    arrayList3.add(c0bog2);
                    arrayList5.add(c0bog2);
                }
            }
        }
        final List<C0BOG> listLJII2 = data.LJII();
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0BOE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<C0BOG> list = listLJII2;
                if (list != null) {
                    ProductionViewModel productionViewModel = this;
                    for (C0BOG c0bog3 : list) {
                        if (c0bog3.LIZJ() && c0bog3.LJIILJJIL == null) {
                            productionViewModel.al1().LIZ(c0bog3, SelectSource.ServerSource);
                        }
                    }
                }
            }
        });
        this.p.postValue(arrayList);
        this.q.postValue(arrayList3);
        this.o.postValue(arrayList5);
    }

    public final void cl1(int i, String errMsg) {
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        C544510LHa c544510LHa = new C544510LHa();
        c544510LHa.errorCode = i;
        c544510LHa.errorMsg = errMsg;
        Bundle bundle = new Bundle();
        bundle.putString("from_open_id", (String) this.f.getValue());
        bundle.putInt("select_video_number", 0);
        c544510LHa.extras = bundle;
        dl1(c544510LHa);
    }

    public static void el1(Activity activity, Integer num) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(activity);
        duxAlertDialogBuilder.title("使用说明");
        duxAlertDialogBuilder.body(new StyleController() { // from class: X.0Vhg
            @Override // com.bytedance.dux.dialog.alert.StyleController
            public final void attachToDialog(DuxAlertDialog dialog) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
            }

            @Override // com.bytedance.dux.dialog.alert.StyleController
            public final void attachToParent(Context context, FrameLayout parent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                TextView textView = new TextView(context);
                textView.setText(C809020Vhh.LIZ().LIZIZ());
                textView.setTextSize(14.0f);
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse2));
                MaxHeightScrollView maxHeightScrollView = new MaxHeightScrollView(context, null, 6);
                maxHeightScrollView.setVerticalScrollBarEnabled(false);
                maxHeightScrollView.setMaxHeight((int) UIUtils.dip2Px(context, 300.0f));
                maxHeightScrollView.setMinimumHeight((int) UIUtils.dip2Px(context, 100.0f));
                maxHeightScrollView.addView(textView);
                parent.addView(maxHeightScrollView, new FrameLayout.LayoutParams(-1, -2));
            }
        });
        DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, "知道了", new DialogInterface.OnClickListener() { // from class: X.1EJN
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }, (ButtonStyleController.TextColorType) null, 4, (Object) null);
        DuxAlertDialog duxAlertDialogLIZ = duxAlertDialogBuilder.LIZ();
        Window window = duxAlertDialogLIZ.getWindow();
        if (window != null && num != null) {
            window.setWindowAnimations(num.intValue());
        }
        if (!activity.isFinishing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogLIZ);
            OpenLocalDataManager.LIZ().storeBoolean("card_has_show_explanation_dialog", true);
        }
    }

    public ProductionViewModel(FragmentActivity activity, Bundle intentExtra) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intentExtra, "intentExtra");
        this.a = intentExtra;
        this.b = "ProductionViewModel";
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 183));
        this.d = lazy;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 182));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 184));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 224));
        this.h = new WeakReference<>(activity);
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(153));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 222));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 223));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("是否保存此次修改并返回\n");
        sb.append((String) lazy.getValue());
        this.l = StringBuilderCache.release(sb);
        this.f11473m = new MutableLiveData<>(Boolean.TRUE);
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(434));
        this.o = new MutableLiveData<>(new ArrayList());
        this.p = new MutableLiveData<>(new ArrayList());
        this.q = new MutableLiveData<>();
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 185));
        this.s = new MutableLiveData<>();
        this.f11474t = new MutableLiveData<>();
    }

    public final void bl1(String eventName, Function1<? super EventJsonBuilder, Unit> function1) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("client_key", (String) this.j.getValue());
        eventJsonBuilderNewBuilder.addValuePair("client_name", (String) this.d.getValue());
        C544600LHj c544600LHj = this.c;
        if (c544600LHj != null) {
            str = c544600LHj.LJ;
        } else {
            str = null;
        }
        eventJsonBuilderNewBuilder.addValuePair("sdk_version", str);
        boolean zLIZ = C0LHO.LIZ();
        String str3 = ProfileManager.VERSION;
        if (!zLIZ) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        eventJsonBuilderNewBuilder.addValuePair("is_cold_start", str2);
        eventJsonBuilderNewBuilder.addValuePair("opensdk_type", "card");
        eventJsonBuilderNewBuilder.addValuePair("external_app_display_video_num", (Integer) this.k.getValue());
        eventJsonBuilderNewBuilder.addValuePair("dysdk_open_id", (String) this.f.getValue());
        if (!Intrinsics.areEqual(this.f11473m.getValue(), Boolean.TRUE)) {
            str3 = "0";
        }
        eventJsonBuilderNewBuilder.addValuePair("is_edit_status", str3);
        if (function1 != null) {
            Intrinsics.checkNotNull(eventJsonBuilderNewBuilder);
            function1.invoke(eventJsonBuilderNewBuilder);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, eventJsonBuilderNewBuilder.build(), "com.ss.android.ugc.aweme.openplatform.cardmanagement.ProductionViewModel", "com.ss.android.ugc.aweme.openplatform.cardmanagement.ProductionViewModel", "mobEvent", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "0");
    }
}
