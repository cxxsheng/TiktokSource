package com.ss.android.ugc.aweme.ecg;

import X.C01XE;
import X.C0RLE;
import X.C0XNL;
import X.C1898580zOf;
import X.C1898770zOy;
import X.C1G59;
import X.C564260Lxt;
import X.C652702Zu;
import X.InterfaceC1286490jTQ;
import X.InterfaceC1358630lLm;
import X.InterfaceC288220BBh;
import Y.AFunctionS464S0100000_32;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.GlobalProxyLancet;
import com.bytedance.android.alog.Alog;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.apm.ApmAgent;
import com.bytedance.apm.alog.IALogActiveUploadObserver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.prefetchv2.PrefetchConfigKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.gson.annotations.SerializedName;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ecg.EcgNetWorkStreamHelper;
import com.ss.android.ugc.aweme.ecg.EcgServiceApi;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS172S1200000_48;
import kotlin.jvm.internal.ALambdaS222S1100000_48;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class BBoxEcgDialog extends BottomSheetDialogFragment {
    public EditText emailInput;
    public boolean isSending;
    public View sendBg;
    public TextView sendText;
    public final String TAG = "BBoxEcgDialog";
    public final Lazy keva$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(465));
    public List<C652702Zu> beans = CollectionsKt__CollectionsKt.emptyList();

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        setPeekHeight();
    }

    public final Keva getKeva() {
        return (Keva) this.keva$delegate.getValue();
    }

    private final void setPeekHeight() {
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2 = getView();
        Object parent = null;
        if (view2 != null) {
            parent = view2.getParent();
        }
        if ((parent instanceof View) && (view = (View) parent) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ehu)) != null) {
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 600, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = iRoundToInt;
            }
            bottomSheetBehaviorFrom.setPeekHeight(iRoundToInt);
        }
    }

    public final void refreshSendButton() {
        if (checkState()) {
            TextView textView = this.sendText;
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF"));
            }
            View view = this.sendBg;
            if (view != null) {
                view.setBackgroundResource(R.drawable.__res_0x7f082641);
                return;
            }
            return;
        }
        TextView textView2 = this.sendText;
        if (textView2 != null) {
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
        }
        View view2 = this.sendBg;
        if (view2 == null) {
            return;
        }
        view2.setBackgroundResource(R.drawable.__res_0x7f082640);
    }

    public final boolean checkState() {
        String string;
        Editable text;
        List<C652702Zu> list = this.beans;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((C652702Zu) obj).LIZIZ) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        EditText editText = this.emailInput;
        if (editText == null || (text = editText.getText()) == null || (string = text.toString()) == null) {
            string = "";
        }
        if (string.length() == 0 || this.isSending) {
            return false;
        }
        return true;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f120294);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        SimpleItemAnimator simpleItemAnimator;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        EditText editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hxr);
        this.emailInput = editText;
        if (editText != null) {
            editText.setText(getKeva().getString("email", ""));
        }
        EditText editText2 = this.emailInput;
        if (editText2 != null) {
            editText2.addTextChangedListener(new TextWatcher() { // from class: X.12ac
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    this.a.getKeva().storeString("email", String.valueOf(editable));
                    this.a.refreshSendButton();
                }
            });
        }
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vp6);
        recyclerView.setLayoutManager(new LinearLayoutManager(view.getContext(), 1, false));
        final EcgFileItemAdapter ecgFileItemAdapter = new EcgFileItemAdapter();
        recyclerView.setAdapter(ecgFileItemAdapter);
        ecgFileItemAdapter.a = new InterfaceC288220BBh() { // from class: X.12ad
            @Override // X.InterfaceC288220BBh
            public final void LIZ() {
                this.LIZ.refreshSendButton();
            }
        };
        RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
        if ((itemAnimator instanceof SimpleItemAnimator) && (simpleItemAnimator = (SimpleItemAnimator) itemAnimator) != null) {
            simpleItemAnimator.setSupportsChangeAnimations(false);
        }
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Ri
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view2, parent, state);
                float f = 5;
                outRect.top = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                outRect.bottom = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
        });
        this.sendText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._29__res_0x7f0abdc5);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dsd);
        this.sendBg = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.ecg.BBoxEcgDialog.onViewCreated.4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, AnonymousClass4.class.getName());
                        LIZ(this, view2);
                    }
                }

                /* JADX WARN: Type inference failed for: r1v5, types: [com.ss.android.ugc.aweme.ecg.BBoxEcgDialog$onViewCreated$4$1] */
                public static void LIZ(AnonymousClass4 anonymousClass4, View view2) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
                    String logDirPath;
                    String simpleName = null;
                    if (BBoxEcgDialog.this.checkState()) {
                        BBoxEcgDialog bBoxEcgDialog = BBoxEcgDialog.this;
                        bBoxEcgDialog.isSending = true;
                        TextView textView = bBoxEcgDialog.sendText;
                        if (textView != null) {
                            textView.setText("sending...");
                        }
                        View view3 = BBoxEcgDialog.this.sendBg;
                        if (view3 != null) {
                            view3.setBackgroundResource(R.drawable.__res_0x7f082640);
                        }
                        List<C652702Zu> list = BBoxEcgDialog.this.beans;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : list) {
                            if (((C652702Zu) obj).LIZIZ) {
                                arrayList.add(obj);
                            }
                        }
                        EditText editText3 = BBoxEcgDialog.this.emailInput;
                        Intrinsics.checkNotNull(editText3);
                        final String email = editText3.getText().toString();
                        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: X.02Zv
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t2, T t3) {
                                return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C652702Zu) t2).LIZJ), Long.valueOf(((C652702Zu) t3).LIZJ));
                            }
                        });
                        new BBoxUploader();
                        long j = 1000;
                        final long j2 = ((C652702Zu) CollectionsKt___CollectionsKt.first(listSortedWith)).LIZJ / j;
                        final long j3 = ((C652702Zu) CollectionsKt___CollectionsKt.last(listSortedWith)).LIZJ / j;
                        final BBoxEcgDialog bBoxEcgDialog2 = BBoxEcgDialog.this;
                        final ?? r1 = new InterfaceC1358630lLm() { // from class: com.ss.android.ugc.aweme.ecg.BBoxEcgDialog.onViewCreated.4.1
                            @Override // X.InterfaceC1358630lLm
                            public final void onSuccess() {
                                MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS222S1100000_48(bBoxEcgDialog2, "success", 3));
                            }

                            @Override // X.InterfaceC1358630lLm
                            public final void LIZ(Exception exc, String str) {
                                MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS172S1200000_48(bBoxEcgDialog2, str, exc, 4));
                            }
                        };
                        Intrinsics.checkNotNullParameter(email, "email");
                        try {
                            Field declaredField = ALog.LogInstance.class.getDeclaredField("LIZ");
                            declaredField.setAccessible(true);
                            Object obj2 = declaredField.get(C1898580zOf.LIZ());
                            Field declaredField2 = Alog.class.getDeclaredField("LIZIZ");
                            declaredField2.setAccessible(true);
                            Object obj3 = declaredField2.get(obj2);
                            if (obj3 == null || (logDirPath = obj3.toString()) == null) {
                                logDirPath = ALog.sConfig.getLogDirPath();
                            }
                            ApmAgent.activeUploadAlog(logDirPath, j2, j3, "ECG_TRACE", new IALogActiveUploadObserver() { // from class: X.12ae
                                @Override // com.bytedance.apm.alog.IALogActiveUploadObserver
                                public final void flushAlogDataToFile() throws InterruptedException {
                                    ALog.syncFlush();
                                    ALog.syncFlush();
                                    Thread.sleep(2000L);
                                }
                            }, new InterfaceC1286490jTQ() { // from class: X.19L2
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r1v1, types: [X.0f5l] */
                                @Override // X.InterfaceC1286490jTQ
                                public final void LIZ(JSONObject jSONObject, boolean z) {
                                    if (z) {
                                        Lazy<EcgServiceApi> lazy = EcgNetWorkStreamHelper.LIZ;
                                        int iLIZ = ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZ();
                                        C2268221DjV.LIZ().getApplicationService().getClass();
                                        String serverDeviceId = TeaAgent.getServerDeviceId();
                                        Intrinsics.checkNotNullExpressionValue(serverDeviceId, "getDeviceId(...)");
                                        ObservableSource observableSourceCompose = EcgNetWorkStreamHelper.LIZ.getValue().triggerSlardarFetechTask(new Object(iLIZ, serverDeviceId, j2, j3, "Android", email) { // from class: X.0f5l

                                            @SerializedName("appId")
                                            public final int LIZ;

                                            @SerializedName("did")
                                            public final String LIZIZ;

                                            @SerializedName("startTime")
                                            public final long LIZJ;

                                            @SerializedName("endTime")
                                            public final long LIZLLL;

                                            @SerializedName("platform")
                                            public final String LJ;

                                            @SerializedName("email")
                                            public final String LJFF;

                                            public final Object[] LIZ() {
                                                return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), this.LJ, this.LJFF};
                                            }

                                            public final boolean equals(Object obj4) {
                                                if (this == obj4) {
                                                    return true;
                                                }
                                                if (obj4 instanceof C1118060f5l) {
                                                    return CheckNpe.checkEqual(((C1118060f5l) obj4).LIZ(), LIZ());
                                                }
                                                return false;
                                            }

                                            public final int hashCode() {
                                                return Objects.hash(LIZ());
                                            }

                                            public final String toString() {
                                                return CheckNpe.toStringFormat("SlardarUploadRequestParams:%s,%s,%s,%s,%s,%s", LIZ());
                                            }

                                            {
                                                Intrinsics.checkNotNullParameter(serverDeviceId, "did");
                                                Intrinsics.checkNotNullParameter(platform, "platform");
                                                Intrinsics.checkNotNullParameter(email, "email");
                                                this.LIZ = iLIZ;
                                                this.LIZIZ = serverDeviceId;
                                                this.LIZJ = j;
                                                this.LIZLLL = j;
                                                this.LJ = platform;
                                                this.LJFF = email;
                                            }
                                        }).compose(new ObservableTransformer() { // from class: com.ss.android.ugc.aweme.ecg.EcgNetWorkStreamHelper$Companion$io_Main$1
                                            @Override // io.reactivex.ObservableTransformer
                                            public final ObservableSource<Object> apply(Observable<C01XE<Object>> upstream) {
                                                Intrinsics.checkNotNullParameter(upstream, "upstream");
                                                return upstream.subscribeOn(Schedulers.io()).onErrorResumeNext(new Function() { // from class: X.0sYP
                                                    @Override // io.reactivex.functions.Function
                                                    public final Object apply(Object obj4) {
                                                        Throwable ts = (Throwable) obj4;
                                                        Intrinsics.checkNotNullParameter(ts, "ts");
                                                        return Observable.error(new Throwable(ts));
                                                    }
                                                }).flatMap(new AFunctionS464S0100000_32(new Function1<C01XE<Object>, ObservableSource<Object>>() { // from class: com.ss.android.ugc.aweme.ecg.EcgNetWorkStreamHelper$Companion$io_Main$1.2
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public /* bridge */ /* synthetic */ ObservableSource<Object> invoke(C01XE<Object> c01xe) {
                                                        C01XE<Object> tBaseModel = c01xe;
                                                        Intrinsics.checkNotNullParameter(tBaseModel, "tBaseModel");
                                                        tBaseModel.getClass();
                                                        StringBuilder sb = StringBuilderCache.get();
                                                        sb.append("code:");
                                                        sb.append(0);
                                                        sb.append(", error_msg:");
                                                        sb.append((String) null);
                                                        return Observable.error(new Throwable(StringBuilderCache.release(sb)));
                                                    }
                                                }, 55)).observeOn(AndroidSchedulers.mainThread());
                                            }
                                        });
                                        final InterfaceC1358630lLm interfaceC1358630lLm = r1;
                                        observableSourceCompose.subscribe(new Observer<Boolean>() { // from class: X.0lLl
                                            @Override // io.reactivex.Observer
                                            public final void onComplete() {
                                            }

                                            @Override // io.reactivex.Observer
                                            public final void onSubscribe(Disposable d) {
                                                Intrinsics.checkNotNullParameter(d, "d");
                                            }

                                            @Override // io.reactivex.Observer
                                            public final void onError(Throwable e) {
                                                Intrinsics.checkNotNullParameter(e, "e");
                                                InterfaceC1358630lLm interfaceC1358630lLm2 = interfaceC1358630lLm;
                                                if (interfaceC1358630lLm2 != null) {
                                                    interfaceC1358630lLm2.LIZ(new Exception(e), e.getMessage());
                                                }
                                            }

                                            @Override // io.reactivex.Observer
                                            public final void onNext(Boolean bool) {
                                                if (bool.booleanValue()) {
                                                    InterfaceC1358630lLm interfaceC1358630lLm2 = interfaceC1358630lLm;
                                                    if (interfaceC1358630lLm2 != null) {
                                                        interfaceC1358630lLm2.onSuccess();
                                                        return;
                                                    }
                                                    return;
                                                }
                                                InterfaceC1358630lLm interfaceC1358630lLm3 = interfaceC1358630lLm;
                                                if (interfaceC1358630lLm3 == null) {
                                                    return;
                                                }
                                                interfaceC1358630lLm3.LIZ(new Exception(""), "error");
                                            }
                                        });
                                        return;
                                    }
                                    String string = PrefetchConfigKt.toStringMap(jSONObject).toString();
                                    InterfaceC1358630lLm interfaceC1358630lLm2 = r1;
                                    if (interfaceC1358630lLm2 == null) {
                                        return;
                                    }
                                    interfaceC1358630lLm2.LIZ(new Exception(string), string);
                                }
                            });
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ecg.BBoxUploader", "uplaodALog2Slardar", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass4.toString());
                            sb.append(',');
                            if (view2 != null) {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ecg.BBoxEcgDialog$onViewCreated$4", "com_ss_android_ugc_aweme_ecg_BBoxEcgDialog$onViewCreated$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: com.ss.android.ugc.aweme.ecg.BBoxEcgDialog.onViewCreated.5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws InterruptedException {
                StringBuffer stringBuffer = new StringBuffer();
                int i = 0;
                do {
                    stringBuffer.append("-ECGFlush-");
                    i++;
                } while (i < 200);
                String string = stringBuffer.toString();
                Intrinsics.checkNotNullExpressionValue(string, "let(...)");
                int i2 = 0;
                do {
                    C1G59.LJI(C0RLE.LIZIZ, string);
                    i2++;
                } while (i2 < 4097);
                ALog.LogInstance logInstanceLIZ = C1898580zOf.LIZ();
                if (logInstanceLIZ != null) {
                    logInstanceLIZ.LIZ.LJIILJJIL();
                }
                ALog.syncFlush();
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ecg.BBoxEcgDialog$onViewCreated$5", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                BBoxEcgDialog bBoxEcgDialog = this;
                List<String> aLogFiles = ALog.getALogFiles(0L, System.currentTimeMillis() / 1000);
                Intrinsics.checkNotNullExpressionValue(aLogFiles, "getALogFiles(...)");
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(aLogFiles, 10));
                for (String str : aLogFiles) {
                    Intrinsics.checkNotNull(str);
                    arrayList.add(C1898770zOy.LIZ(str, false));
                }
                List listReversed = CollectionsKt___CollectionsKt.reversed(CollectionsKt___CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: X.02QT
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t2, T t3) {
                        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((File) t2).lastModified()), Long.valueOf(((File) t3).lastModified()));
                    }
                }));
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listReversed, 10));
                Iterator it = listReversed.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new C652702Zu((File) it.next()));
                }
                bBoxEcgDialog.beans = arrayList2;
                for (C652702Zu c652702Zu : this.beans) {
                    if (c652702Zu.LIZJ > System.currentTimeMillis() - 120000) {
                        c652702Zu.LIZIZ = true;
                    }
                }
                BBoxEcgDialog bBoxEcgDialog2 = this;
                MapModeKtxKt.runOnUiThread(bBoxEcgDialog2, 0L, new ALambdaS564S0200000_39(ecgFileItemAdapter, bBoxEcgDialog2, 87));
            }
        }));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1ef8, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "<this>");
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setOutlineProvider(new C564260Lxt(fRoundToInt, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, true, true, false, false));
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setClipToOutline(true);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
