package com.bytedance.android.livesdk.rank.setting.participate;

import X.C06SV;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1233750i6M;
import X.C1636940saf;
import X.C1636950sag;
import X.C1636980saj;
import X.C1636990sak;
import X.C1637010sam;
import X.C20936016pX;
import X.C658270Pl8;
import X.C855703Fw;
import X.InterfaceC1430390nDW;
import X.InterfaceC1461790o2A;
import X.InterfaceC1642330sjM;
import X.InterfaceC20867216eR;
import Y.ACListenerS108S0300000_32;
import Y.AConsumerS119S0100000_32;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.BaseAdapter;
import android.widget.CompoundButton;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.Switch;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.utils.DialogUIHelper;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS306S0300000_32;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.ALambdaS56S0210000_32;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes27.dex */
public final class ParticipateSettingDialog extends LiveDialogFragment {
    public static final C1637010sam Companion = new Object() { // from class: X.0sam
    };
    public CompositeDisposable cd;
    public InterfaceC1642330sjM roomDataService;
    public C1233750i6M viewModel;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final IParticipateSettingApi apiService = (IParticipateSettingApi) ((InterfaceC1430390nDW) C658270Pl8.LIZ(InterfaceC1430390nDW.class)).getService(IParticipateSettingApi.class);
    public final Lazy logger$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 358));
    public final ParticipateSettingDialog$adapter$1 adapter = new BaseAdapter() { // from class: com.bytedance.android.livesdk.rank.setting.participate.ParticipateSettingDialog$adapter$1
        public final Lazy a;

        @Override // android.widget.Adapter
        public final long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            C1233750i6M c1233750i6M = this.b.viewModel;
            if (c1233750i6M == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c1233750i6M = null;
            }
            List<C1636950sag> value = c1233750i6M.c.getValue();
            Intrinsics.checkNotNull(value);
            return value.size();
        }

        {
            this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this.b, 357));
        }

        @Override // android.widget.Adapter
        /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
        public final C1636950sag getItem(int i) {
            C1233750i6M c1233750i6M = this.b.viewModel;
            if (c1233750i6M == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c1233750i6M = null;
            }
            List<C1636950sag> value = c1233750i6M.c.getValue();
            Intrinsics.checkNotNull(value);
            return value.get(i);
        }

        @Override // android.widget.Adapter
        public final View getView(int i, View view, ViewGroup viewGroup) throws Throwable {
            C1636990sak c1636990sak;
            if (view == null) {
                view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate((LayoutInflater) this.a.getValue(), R.layout.__res_0x7f0d37ae, viewGroup, false);
                Intrinsics.checkNotNullExpressionValue(view, "inflate(...)");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s39);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s3__res_0x7f0a7da6);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s38);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                c1636990sak = new C1636990sak((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, (Switch) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                view.setTag(c1636990sak);
                DialogUIHelper.INSTANCE.updateUI(true, new ALambdaS863S0100000_32(c1636990sak, 356));
            } else {
                Object tag = view.getTag();
                Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.bytedance.android.livesdk.rank.setting.participate.ParticipateSettingDialog.ViewHolder");
                c1636990sak = (C1636990sak) tag;
            }
            final C1636950sag item = getItem(i);
            TextView textView = c1636990sak.LIZ;
            TextView textView2 = c1636990sak.LIZIZ;
            Switch r3 = c1636990sak.LIZJ;
            String string = this.b.getString(R.string.__res_0x7f116636);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{item.LIZIZ}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
            textView2.setText(item.LIZJ);
            UtilityKotlinExtentionsKt.LJJIFFI(textView2, !StringsKt__StringsKt.isBlank(item.LIZJ));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(r3, null);
            int i2 = C1636980saj.LIZ[item.LJ.ordinal()];
            if (i2 != 1 && i2 != 2) {
                if (i2 != 3) {
                    if (i2 == 4) {
                        r3.setChecked(false);
                        r3.setEnabled(false);
                        r3.setAlpha(0.5f);
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    r3.setChecked(false);
                    r3.setEnabled(true);
                    r3.setAlpha(1.0f);
                }
            } else {
                r3.setChecked(true);
                r3.setEnabled(true);
                r3.setAlpha(1.0f);
            }
            final ParticipateSettingDialog participateSettingDialog = this.b;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(r3, new CompoundButton.OnCheckedChangeListener() { // from class: X.0sal
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    participateSettingDialog.onToggleSetting(item, z);
                }
            });
            return view;
        }
    };

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final void initDialogUI() {
        DialogUIHelper.INSTANCE.updateUI(true, new ALambdaS833S0100000_2(this, 123));
    }

    public final C1636940saf getLogger() {
        return (C1636940saf) this.logger$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        CompositeDisposable compositeDisposable = this.cd;
        if (compositeDisposable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cd");
            compositeDisposable = null;
        }
        compositeDisposable.dispose();
    }

    private final void fetchSettings() {
        String ownerUserIdString;
        long roomId;
        Object obj;
        IRoom room;
        IRoom room2;
        InterfaceC1642330sjM interfaceC1642330sjM = this.roomDataService;
        if (interfaceC1642330sjM == null || (room2 = interfaceC1642330sjM.k6()) == null || (ownerUserIdString = room2.getOwnerUserIdString()) == null) {
            ownerUserIdString = "";
        }
        InterfaceC1642330sjM interfaceC1642330sjM2 = this.roomDataService;
        if (interfaceC1642330sjM2 != null && (room = interfaceC1642330sjM2.k6()) != null) {
            roomId = room.getRoomId();
        } else {
            roomId = 0;
        }
        try {
            Disposable disposableSubscribe = RxUtilKt.LJ(this.apiService.getStatusList(roomId, KtExtFunsKt.parseLong(ownerUserIdString), ownerUserIdString)).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 941), 423), new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 942), 423));
            CompositeDisposable compositeDisposable = this.cd;
            if (compositeDisposable == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cd");
                compositeDisposable = null;
            }
            RxUtilKt.LIZIZ(disposableSubscribe, compositeDisposable);
            Result.m1866constructorimpl(disposableSubscribe);
            obj = disposableSubscribe;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ra.set.par28.par29", "fetset1", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetchSettings error + ");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            ALogger.e("ParticipateSetting", StringBuilderCache.release(sb));
        }
    }

    @JvmStatic
    public static final ParticipateSettingDialog newInstance(InterfaceC1642330sjM roomDataService) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        ParticipateSettingDialog participateSettingDialog = new ParticipateSettingDialog();
        participateSettingDialog.roomDataService = roomDataService;
        return participateSettingDialog;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120bb6);
        this.cd = new CompositeDisposable();
        this.viewModel = (C1233750i6M) ViewModelProviders.of(this).get(C1233750i6M.class);
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        String ownerUserIdString;
        IRoom room;
        IRoom room2;
        Window window;
        super.onActivityCreated(bundle);
        Context context = getContext();
        if (context == null) {
            dismiss();
            return;
        }
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.0sap
            @Override // X.InterfaceC1461790o2A
            public final boolean LIZ(int i) {
                return false;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return true;
            }
        });
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setGravity(80);
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        LayoutParamExtensionsKt.LJIIJ(_$_findCachedViewById(R.id.s3_), (int) C06SV.LIZ(context, 484.0f));
        ListView listView = (ListView) _$_findCachedViewById(R.id.s3__res_0x7f0a7da9);
        Long lValueOf = null;
        listView.setDivider(null);
        listView.setClickable(false);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnItemClickListener(listView, null);
        listView.setAdapter((ListAdapter) this.adapter);
        C1233750i6M c1233750i6M = this.viewModel;
        if (c1233750i6M == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1233750i6M = null;
        }
        c1233750i6M.a.observeForever(new C855703Fw(new ALambdaS886S0100000_2(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO)));
        C1233750i6M c1233750i6M2 = this.viewModel;
        if (c1233750i6M2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1233750i6M2 = null;
        }
        c1233750i6M2.b.observeForever(new C855703Fw(new ALambdaS886S0100000_2(this, 148)));
        C1233750i6M c1233750i6M3 = this.viewModel;
        if (c1233750i6M3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1233750i6M3 = null;
        }
        c1233750i6M3.c.observeForever(new C855703Fw(new ALambdaS916S0100000_32(this, 943)));
        C1636940saf logger = getLogger();
        Pair[] pairArr = new Pair[2];
        InterfaceC1642330sjM interfaceC1642330sjM = logger.LIZ;
        if (interfaceC1642330sjM != null && (room2 = interfaceC1642330sjM.k6()) != null) {
            ownerUserIdString = room2.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        pairArr[0] = TuplesKt.to("anchor_id", String.valueOf(ownerUserIdString));
        InterfaceC1642330sjM interfaceC1642330sjM2 = logger.LIZ;
        if (interfaceC1642330sjM2 != null && (room = interfaceC1642330sjM2.k6()) != null) {
            lValueOf = Long.valueOf(room.getRoomId());
        }
        pairArr[1] = TuplesKt.to("room_id", String.valueOf(lValueOf));
        Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(mapMapOf);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_anchor_ranklist_setting_banner_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            fetchSettings();
            initDialogUI();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void onToggleSetting(final C1636950sag item, final boolean z) {
        final String ownerUserIdString;
        final long roomId;
        final ParticipateStatus participateStatus;
        ParticipateStatus participateStatus2;
        IRoom room;
        IRoom room2;
        Intrinsics.checkNotNullParameter(item, "item");
        InterfaceC1642330sjM interfaceC1642330sjM = this.roomDataService;
        if (interfaceC1642330sjM == null || (room2 = interfaceC1642330sjM.k6()) == null || (ownerUserIdString = room2.getOwnerUserIdString()) == null) {
            ownerUserIdString = "";
        }
        InterfaceC1642330sjM interfaceC1642330sjM2 = this.roomDataService;
        if (interfaceC1642330sjM2 != null && (room = interfaceC1642330sjM2.k6()) != null) {
            roomId = room.getRoomId();
        } else {
            roomId = 0;
        }
        if (z) {
            participateStatus = ParticipateStatus.Normal;
        } else {
            participateStatus = ParticipateStatus.Exited;
        }
        if (!z) {
            participateStatus2 = ParticipateStatus.Normal;
        } else {
            participateStatus2 = ParticipateStatus.Exited;
        }
        final ALambdaS306S0300000_32 aLambdaS306S0300000_32 = new ALambdaS306S0300000_32(item, participateStatus2, this, 31);
        Function0<Result<? extends Disposable>> function0 = new Function0<Result<? extends Disposable>>() { // from class: com.bytedance.android.livesdk.rank.setting.participate.ParticipateSettingDialog$onToggleSetting$doChange$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Result<? extends Disposable> invoke() {
                return Result.m1865boximpl(m319invoked1pmJ48());
            }

            /* renamed from: invoke-d1pmJ48, reason: not valid java name */
            public final Object m319invoked1pmJ48() {
                Object obj;
                C1636950sag c1636950sag = item;
                ParticipateStatus participateStatus3 = participateStatus;
                c1636950sag.getClass();
                Intrinsics.checkNotNullParameter(participateStatus3, "<set-?>");
                c1636950sag.LJ = participateStatus3;
                C1233750i6M c1233750i6M = this.viewModel;
                CompositeDisposable compositeDisposable = null;
                if (c1233750i6M == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    c1233750i6M = null;
                }
                MutableLiveData<List<C1636950sag>> mutableLiveData = c1233750i6M.c;
                C1233750i6M c1233750i6M2 = this.viewModel;
                if (c1233750i6M2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    c1233750i6M2 = null;
                }
                mutableLiveData.setValue(c1233750i6M2.c.getValue());
                ParticipateSettingDialog participateSettingDialog = this;
                long j = roomId;
                String str = ownerUserIdString;
                C1636950sag c1636950sag2 = item;
                try {
                    Disposable disposableSubscribe = RxUtilKt.LJ(participateSettingDialog.apiService.updateStatus(j, KtExtFunsKt.parseLong(str), str, c1636950sag2.LIZ, participateStatus.getValue())).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS56S0210000_32(participateSettingDialog, c1636950sag2, z, 7), 423), new AConsumerS119S0100000_32((Function1) new ALambdaS897S0100000_13(aLambdaS306S0300000_32, (Function0<Unit>) 23), 423));
                    CompositeDisposable compositeDisposable2 = participateSettingDialog.cd;
                    if (compositeDisposable2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cd");
                    } else {
                        compositeDisposable = compositeDisposable2;
                    }
                    RxUtilKt.LIZIZ(disposableSubscribe, compositeDisposable);
                    Result.m1866constructorimpl(disposableSubscribe);
                    obj = disposableSubscribe;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.ra.set.par28.ParticipateSettingDialog$onToggleSetting$doChange$1", "invoke-d1pmJ48", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    obj = objCreateFailure;
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
                if (thM1869exceptionOrNullimpl != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onToggleSetting error + ");
                    sb.append(thM1869exceptionOrNullimpl.getMessage());
                    ALogger.e("ParticipateSetting", StringBuilderCache.release(sb));
                }
                return obj;
            }
        };
        if (z) {
            getLogger().LIZJ(item, false);
            function0.invoke();
        } else {
            getLogger().LIZJ(item, true);
            showConfirm(item, new ALambdaS481S0200000_8(function0, (Function0<? extends Result<? extends Disposable>>) aLambdaS306S0300000_32, (Function0<Unit>) 39));
        }
    }

    public final void showConfirm(final C1636950sag item, final Function1<? super Boolean, Unit> onResult) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        LiveDialog.Builder builder = new LiveDialog.Builder(getContext(), 0);
        builder.LIZ.LIZ = 4;
        String string = getString(R.string.__res_0x7f116635);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{item.LIZIZ}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        builder.LIZ.LIZJ = str;
        String string2 = getString(R.string.__res_0x7f116634);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{item.LIZIZ}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        builder.LIZ.LIZLLL = str2;
        builder.LIZJ(0, "退出排名", new ACListenerS108S0300000_32(onResult, this, item, 1));
        builder.LIZJ(1, "取消", new ACListenerS108S0300000_32(onResult, this, item, 2));
        builder.LIZ.LJII = new DialogInterface.OnCancelListener() { // from class: X.0sah
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                onResult.invoke(Boolean.FALSE);
                this.getLogger().LIZIZ(item, true);
            }
        };
        builder.LJII();
        C1636940saf logger = getLogger();
        logger.getClass();
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(logger.LIZ(item));
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_anchor_hourly_rank_popup_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d37ad, viewGroup, false);
    }
}
