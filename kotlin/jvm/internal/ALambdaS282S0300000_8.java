package kotlin.jvm.internal;

import X.AbstractC376660Eiz;
import X.AbstractC380560EpH;
import X.C0EV9;
import X.C0F10;
import X.C0FE9;
import X.C0FHG;
import X.C0FQH;
import X.C0FQI;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C370530EXw;
import X.C376850EjI;
import X.C376900EjN;
import X.C376910EjO;
import X.C376980EjV;
import X.C377370Ek8;
import X.C377390EkA;
import X.C377420EkD;
import X.C377590EkU;
import X.C377670Ekc;
import X.C377690Eke;
import X.C377700Ekf;
import X.C377810Ekq;
import X.C377820Ekr;
import X.C377860Ekv;
import X.C377910El0;
import X.C377990El8;
import X.C378090ElI;
import X.C378260ElZ;
import X.C378450Els;
import X.C378650EmC;
import X.C379650Eno;
import X.C380870Epm;
import X.C380970Epw;
import X.C381070Eq6;
import X.C381810ErI;
import X.C387650F1s;
import X.C392820FLp;
import X.C393380FNt;
import X.C396870FaU;
import X.InterfaceC372210Ebo;
import X.InterfaceC376690Ej2;
import X.InterfaceC376930EjQ;
import X.InterfaceC377530EkO;
import X.InterfaceC379550Ene;
import X.InterfaceC379770Eo0;
import X.InterfaceC393410FNw;
import X.ViewOnAttachStateChangeListenerC393360FNr;
import android.os.SystemClock;
import androidx.compose.foundation.lazy.LazyListItemProviderImpl;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.layout.NearestRangeKeyIndexMap;
import androidx.compose.foundation.relocation.BringIntoViewResponderNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import androidx.compose.ui.platform.AbstractComposeView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.sdk.group.GroupSpeakableMemberSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberListViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.model.RelationMemberListViewModel;
import com.ss.android.ugc.aweme.im.sdk.searchshare.HuolongguoCreateGroupMemberFragment;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.IImShareService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.localize.common.mob.DbSqlOperateMobBuilder;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeLog;
import com.ss.android.ugc.aweme.localize.core.storage.common.StorageOperateParam;
import com.ss.android.ugc.aweme.localize.core.storage.db.DbOperateMethod;
import com.ss.android.ugc.aweme.localize.core.storage.db.LocalizeDbManager;
import com.ss.android.ugc.aweme.localize.core.storage.db.StorageActionLog;
import com.ss.android.ugc.aweme.localize.data.database.wcdb.WCDBTableDao;
import com.ss.android.ugc.aweme.localize.service.integrate.database.LocalizeDbException;
import com.ss.android.ugc.aweme.localize.service.storage.read.TableReader;
import com.ss.android.ugc.aweme.localize.storage.model.LocalizeDataNetScene;
import com.ss.android.ugc.aweme.localize.storage.model.LocalizeException;
import com.ss.android.ugc.aweme.localize.storage.model.ReadStrategy;
import com.ss.android.ugc.aweme.resize.ImageResizeState;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.MediaData;
import com.ss.android.ugc.aweme.usercenter.internal.logic.TableUnifyStateManager;
import com.ss.android.ugc.aweme.usercenter.internal.storage.db.MemoryAndDbWriteOperate;
import com.ss.android.ugc.aweme.usercenter.model.BaseIdlModel;
import com.tencent.wcdb.chaincall.Select;
import com.tencent.wcdb.core.Table;
import com.tencent.wcdb.orm.Field;
import com.tencent.wcdb.winq.Expression;
import io.reactivex.subjects.PublishSubject;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.reflect.KClass;

/* loaded from: classes54.dex */
public class ALambdaS282S0300000_8 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS282S0300000_8(InterfaceC376930EjQ interfaceC376930EjQ, InterfaceC376930EjQ<InterfaceC377530EkO> interfaceC376930EjQ2, C377810Ekq c377810Ekq, C377990El8 c377990El8) {
        super(0);
        this.$t = c377990El8;
        this.l0 = interfaceC376930EjQ;
        this.l2 = interfaceC376930EjQ2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS282S0300000_8(C377810Ekq c377810Ekq, C377810Ekq c377810Ekq2, WCDBTableDao<E> wCDBTableDao, Ref.ObjectRef<Expression> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l1 = c377810Ekq;
        this.l2 = c377810Ekq2;
        this.l0 = wCDBTableDao;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS282S0300000_8(C377860Ekv c377860Ekv, C377860Ekv c377860Ekv2, TableReader<InterfaceC377530EkO> tableReader, InterfaceC376690Ej2 interfaceC376690Ej2) {
        super(0);
        this.$t = interfaceC376690Ej2;
        this.l1 = c377860Ekv;
        this.l2 = c377860Ekv2;
        this.l0 = tableReader;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS282S0300000_8(C0FQH c0fqh, C0FQH c0fqh2, List<? extends IMContact> list, Function1<? super List<? extends IMContact>, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l0 = c0fqh;
        this.l1 = c0fqh2;
        this.l2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS282S0300000_8(LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate, C0FHG c0fhg, LayoutNodeLayoutDelegate layoutNodeLayoutDelegate, int i) {
        super(0);
        this.$t = i;
        this.l1 = lookaheadPassDelegate;
        this.l0 = c0fhg;
        this.l2 = layoutNodeLayoutDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS282S0300000_8(AbstractComposeView abstractComposeView, ViewOnAttachStateChangeListenerC393360FNr viewOnAttachStateChangeListenerC393360FNr, InterfaceC393410FNw interfaceC393410FNw, int i) {
        super(0);
        this.$t = i;
        this.l2 = abstractComposeView;
        this.l0 = viewOnAttachStateChangeListenerC393360FNr;
        this.l1 = interfaceC393410FNw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS282S0300000_8(LifecycleOwner lifecycleOwner, KClass kClass, Fragment fragment, int i) {
        super(0);
        this.$t = i;
        this.l1 = lifecycleOwner;
        this.l2 = kClass;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS282S0300000_8(LifecycleOwner lifecycleOwner, KClass kClass, KClass kClass2, int i) {
        super(0);
        this.$t = i;
        this.l0 = lifecycleOwner;
        this.l1 = kClass;
        this.l2 = kClass2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS282S0300000_8(HuolongguoCreateGroupMemberFragment huolongguoCreateGroupMemberFragment, HuolongguoCreateGroupMemberFragment huolongguoCreateGroupMemberFragment2, List<IMUser> list, Map<String, IMUser> map) {
        super(0);
        this.$t = map;
        this.l2 = huolongguoCreateGroupMemberFragment;
        this.l0 = huolongguoCreateGroupMemberFragment2;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS282S0300000_8(MemoryAndDbWriteOperate memoryAndDbWriteOperate, MemoryAndDbWriteOperate<M, E> memoryAndDbWriteOperate2, C378650EmC c378650EmC, List<String> list) {
        super(0);
        this.$t = list;
        this.l2 = memoryAndDbWriteOperate;
        this.l0 = memoryAndDbWriteOperate2;
        this.l1 = c378650EmC;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS282S0300000_8(MemoryAndDbWriteOperate memoryAndDbWriteOperate, MemoryAndDbWriteOperate<M, E> memoryAndDbWriteOperate2, List<? extends E> list, C378650EmC c378650EmC) {
        super(0);
        this.$t = c378650EmC;
        this.l2 = memoryAndDbWriteOperate;
        this.l0 = memoryAndDbWriteOperate2;
        this.l1 = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this);
            case 40:
                return invoke$40(this);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this);
            case 48:
                return invoke$48(this);
            case 49:
                return invoke$49(this);
            case 50:
                return invoke$50(this);
            case 51:
                return invoke$51(this);
            case 52:
                return invoke$52(this);
            case 53:
                return invoke$53(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        return ((InterfaceC376930EjQ) aLambdaS282S0300000_8.l0).LIZJ((C377810Ekq) aLambdaS282S0300000_8.l2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        C370530EXw c370530EXwLLFFF = BringIntoViewResponderNode.LLFFF((BringIntoViewResponderNode) aLambdaS282S0300000_8.l2, (InterfaceC372210Ebo) aLambdaS282S0300000_8.l1, (Function0) aLambdaS282S0300000_8.l0);
        if (c370530EXwLLFFF != null) {
            return ((BringIntoViewResponderNode) aLambdaS282S0300000_8.l2).p.LJJLL(c370530EXwLLFFF);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        return ((InterfaceC376930EjQ) aLambdaS282S0300000_8.l1).LJ((List) aLambdaS282S0300000_8.l0, (C377810Ekq) aLambdaS282S0300000_8.l2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        return ((InterfaceC376930EjQ) aLambdaS282S0300000_8.l1).LJFF((C377910El0) aLambdaS282S0300000_8.l0, (C377810Ekq) aLambdaS282S0300000_8.l2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        String str = ((MemoryAndDbWriteOperate) aLambdaS282S0300000_8.l2).LIZ;
        C378650EmC c378650EmC = (C378650EmC) aLambdaS282S0300000_8.l0;
        return new C378450Els(str, c378650EmC.LIZIZ, c378650EmC.LIZ, CollectionsKt__CollectionsKt.emptyList(), (List) aLambdaS282S0300000_8.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        return ((MemoryAndDbWriteOperate) aLambdaS282S0300000_8.l2).LIZIZ((List) aLambdaS282S0300000_8.l0, (C378650EmC) aLambdaS282S0300000_8.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        C387650F1s c387650F1s = (C387650F1s) ((C0EV9) aLambdaS282S0300000_8.l0).getValue();
        return new LazyListItemProviderImpl((LazyListState) aLambdaS282S0300000_8.l2, c387650F1s, (C0F10) aLambdaS282S0300000_8.l1, new NearestRangeKeyIndexMap((IntRange) ((LazyListState) aLambdaS282S0300000_8.l2).LIZJ.LJ.getValue(), c387650F1s));
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        ViewModelProvider viewModelProviderOf;
        final KClass kClass = (KClass) aLambdaS282S0300000_8.l1;
        ViewModelProvider.Factory factory = new ViewModelProvider.Factory() { // from class: X.0FZV
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass2, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass2, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(kClass.getClass().getSimpleName());
                sb.append(" should be created in the host before being used.");
                IMLog.i("activityViewModel", StringBuilderCache.release(sb));
                T tNewInstance = modelClass.newInstance();
                Intrinsics.checkNotNull(tNewInstance);
                return tNewInstance;
            }
        };
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS282S0300000_8.l0;
        if (lifecycleOwner instanceof Fragment) {
            viewModelProviderOf = ViewModelProviders.of((Fragment) lifecycleOwner, factory);
        } else {
            if (!(lifecycleOwner instanceof FragmentActivity)) {
                return null;
            }
            viewModelProviderOf = ViewModelProviders.of((FragmentActivity) lifecycleOwner, factory);
        }
        if (viewModelProviderOf == null) {
            return null;
        }
        return viewModelProviderOf.get(JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l2).getName(), JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        ViewModelProvider viewModelProviderOf;
        final KClass kClass = (KClass) aLambdaS282S0300000_8.l1;
        ViewModelProvider.Factory factory = new ViewModelProvider.Factory() { // from class: X.0FZW
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass2, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass2, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(kClass.getClass().getSimpleName());
                sb.append(" should be created in the host before being used.");
                IMLog.i("activityViewModel", StringBuilderCache.release(sb));
                T tNewInstance = modelClass.newInstance();
                Intrinsics.checkNotNull(tNewInstance);
                return tNewInstance;
            }
        };
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS282S0300000_8.l0;
        if (lifecycleOwner instanceof Fragment) {
            viewModelProviderOf = ViewModelProviders.of((Fragment) lifecycleOwner, factory);
        } else {
            if (!(lifecycleOwner instanceof FragmentActivity)) {
                return null;
            }
            viewModelProviderOf = ViewModelProviders.of((FragmentActivity) lifecycleOwner, factory);
        }
        if (viewModelProviderOf == null) {
            return null;
        }
        return viewModelProviderOf.get(JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l2).getName(), JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        ViewModelProvider viewModelProviderOf;
        final KClass kClass = (KClass) aLambdaS282S0300000_8.l1;
        ViewModelProvider.Factory factory = new ViewModelProvider.Factory() { // from class: X.0FZX
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass2, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass2, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(kClass.getClass().getSimpleName());
                sb.append(" should be created in the host before being used.");
                IMLog.i("activityViewModel", StringBuilderCache.release(sb));
                T tNewInstance = modelClass.newInstance();
                Intrinsics.checkNotNull(tNewInstance);
                return tNewInstance;
            }
        };
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS282S0300000_8.l0;
        if (lifecycleOwner instanceof Fragment) {
            viewModelProviderOf = ViewModelProviders.of((Fragment) lifecycleOwner, factory);
        } else {
            if (!(lifecycleOwner instanceof FragmentActivity)) {
                return null;
            }
            viewModelProviderOf = ViewModelProviders.of((FragmentActivity) lifecycleOwner, factory);
        }
        if (viewModelProviderOf == null) {
            return null;
        }
        return viewModelProviderOf.get(JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l2).getName(), JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        ViewModelProvider viewModelProviderOf;
        final KClass kClass = (KClass) aLambdaS282S0300000_8.l1;
        ViewModelProvider.Factory factory = new ViewModelProvider.Factory() { // from class: X.0FZY
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass2, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass2, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(kClass.getClass().getSimpleName());
                sb.append(" should be created in the host before being used.");
                IMLog.i("activityViewModel", StringBuilderCache.release(sb));
                T tNewInstance = modelClass.newInstance();
                Intrinsics.checkNotNull(tNewInstance);
                return tNewInstance;
            }
        };
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS282S0300000_8.l0;
        if (lifecycleOwner instanceof Fragment) {
            viewModelProviderOf = ViewModelProviders.of((Fragment) lifecycleOwner, factory);
        } else {
            if (!(lifecycleOwner instanceof FragmentActivity)) {
                return null;
            }
            viewModelProviderOf = ViewModelProviders.of((FragmentActivity) lifecycleOwner, factory);
        }
        if (viewModelProviderOf == null) {
            return null;
        }
        return viewModelProviderOf.get(JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l2).getName(), JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        ViewModelProvider viewModelProviderOf;
        final KClass kClass = (KClass) aLambdaS282S0300000_8.l1;
        ViewModelProvider.Factory factory = new ViewModelProvider.Factory() { // from class: X.0FZZ
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass2, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass2, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(kClass.getClass().getSimpleName());
                sb.append(" should be created in the host before being used.");
                IMLog.i("activityViewModel", StringBuilderCache.release(sb));
                T tNewInstance = modelClass.newInstance();
                Intrinsics.checkNotNull(tNewInstance);
                return tNewInstance;
            }
        };
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS282S0300000_8.l0;
        if (lifecycleOwner instanceof Fragment) {
            viewModelProviderOf = ViewModelProviders.of((Fragment) lifecycleOwner, factory);
        } else {
            if (!(lifecycleOwner instanceof FragmentActivity)) {
                return null;
            }
            viewModelProviderOf = ViewModelProviders.of((FragmentActivity) lifecycleOwner, factory);
        }
        if (viewModelProviderOf == null) {
            return null;
        }
        return viewModelProviderOf.get(JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l2).getName(), JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        ViewModelProvider viewModelProviderOf;
        final KClass kClass = (KClass) aLambdaS282S0300000_8.l1;
        ViewModelProvider.Factory factory = new ViewModelProvider.Factory() { // from class: X.0FZa
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass2, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass2, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(kClass.getClass().getSimpleName());
                sb.append(" should be created in the host before being used.");
                IMLog.i("activityViewModel", StringBuilderCache.release(sb));
                T tNewInstance = modelClass.newInstance();
                Intrinsics.checkNotNull(tNewInstance);
                return tNewInstance;
            }
        };
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS282S0300000_8.l0;
        if (lifecycleOwner instanceof Fragment) {
            viewModelProviderOf = ViewModelProviders.of((Fragment) lifecycleOwner, factory);
        } else {
            if (!(lifecycleOwner instanceof FragmentActivity)) {
                return null;
            }
            viewModelProviderOf = ViewModelProviders.of((FragmentActivity) lifecycleOwner, factory);
        }
        if (viewModelProviderOf == null) {
            return null;
        }
        return viewModelProviderOf.get(JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l2).getName(), JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        ViewModelProvider viewModelProviderOf;
        final KClass kClass = (KClass) aLambdaS282S0300000_8.l1;
        ViewModelProvider.Factory factory = new ViewModelProvider.Factory() { // from class: X.0FZb
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass2, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass2, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(kClass.getClass().getSimpleName());
                sb.append(" should be created in the host before being used.");
                IMLog.i("activityViewModel", StringBuilderCache.release(sb));
                T tNewInstance = modelClass.newInstance();
                Intrinsics.checkNotNull(tNewInstance);
                return tNewInstance;
            }
        };
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS282S0300000_8.l0;
        if (lifecycleOwner instanceof Fragment) {
            viewModelProviderOf = ViewModelProviders.of((Fragment) lifecycleOwner, factory);
        } else {
            if (!(lifecycleOwner instanceof FragmentActivity)) {
                return null;
            }
            viewModelProviderOf = ViewModelProviders.of((FragmentActivity) lifecycleOwner, factory);
        }
        if (viewModelProviderOf == null) {
            return null;
        }
        return viewModelProviderOf.get(JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l2).getName(), JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        ViewModelProvider viewModelProviderOf;
        final KClass kClass = (KClass) aLambdaS282S0300000_8.l1;
        ViewModelProvider.Factory factory = new ViewModelProvider.Factory() { // from class: X.0FZc
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass2, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass2, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(kClass.getClass().getSimpleName());
                sb.append(" should be created in the host before being used.");
                IMLog.i("activityViewModel", StringBuilderCache.release(sb));
                T tNewInstance = modelClass.newInstance();
                Intrinsics.checkNotNull(tNewInstance);
                return tNewInstance;
            }
        };
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS282S0300000_8.l0;
        if (lifecycleOwner instanceof Fragment) {
            viewModelProviderOf = ViewModelProviders.of((Fragment) lifecycleOwner, factory);
        } else {
            if (!(lifecycleOwner instanceof FragmentActivity)) {
                return null;
            }
            viewModelProviderOf = ViewModelProviders.of((FragmentActivity) lifecycleOwner, factory);
        }
        if (viewModelProviderOf == null) {
            return null;
        }
        return viewModelProviderOf.get(JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l2).getName(), JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        ViewModelProvider viewModelProviderOf;
        final KClass kClass = (KClass) aLambdaS282S0300000_8.l1;
        ViewModelProvider.Factory factory = new ViewModelProvider.Factory() { // from class: X.0FZd
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass2, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass2, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(kClass.getClass().getSimpleName());
                sb.append(" should be created in the host before being used.");
                IMLog.i("activityViewModel", StringBuilderCache.release(sb));
                T tNewInstance = modelClass.newInstance();
                Intrinsics.checkNotNull(tNewInstance);
                return tNewInstance;
            }
        };
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS282S0300000_8.l0;
        if (lifecycleOwner instanceof Fragment) {
            viewModelProviderOf = ViewModelProviders.of((Fragment) lifecycleOwner, factory);
        } else {
            if (!(lifecycleOwner instanceof FragmentActivity)) {
                return null;
            }
            viewModelProviderOf = ViewModelProviders.of((FragmentActivity) lifecycleOwner, factory);
        }
        if (viewModelProviderOf == null) {
            return null;
        }
        return viewModelProviderOf.get(JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l2).getName(), JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        ViewModelProvider viewModelProviderOf;
        final KClass kClass = (KClass) aLambdaS282S0300000_8.l1;
        ViewModelProvider.Factory factory = new ViewModelProvider.Factory() { // from class: X.0FZA
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass2, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass2, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(kClass.getClass().getSimpleName());
                sb.append(" should be created in the host before being used.");
                IMLog.i("activityViewModel", StringBuilderCache.release(sb));
                T tNewInstance = modelClass.newInstance();
                Intrinsics.checkNotNull(tNewInstance);
                return tNewInstance;
            }
        };
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS282S0300000_8.l0;
        if (lifecycleOwner instanceof Fragment) {
            viewModelProviderOf = ViewModelProviders.of((Fragment) lifecycleOwner, factory);
        } else {
            if (!(lifecycleOwner instanceof FragmentActivity)) {
                return null;
            }
            viewModelProviderOf = ViewModelProviders.of((FragmentActivity) lifecycleOwner, factory);
        }
        if (viewModelProviderOf == null) {
            return null;
        }
        return viewModelProviderOf.get(JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l2).getName(), JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        ViewModelProvider viewModelProviderOf;
        final KClass kClass = (KClass) aLambdaS282S0300000_8.l1;
        ViewModelProvider.Factory factory = new ViewModelProvider.Factory() { // from class: X.0FZB
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass2, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass2, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(kClass.getClass().getSimpleName());
                sb.append(" should be created in the host before being used.");
                IMLog.i("activityViewModel", StringBuilderCache.release(sb));
                T tNewInstance = modelClass.newInstance();
                Intrinsics.checkNotNull(tNewInstance);
                return tNewInstance;
            }
        };
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS282S0300000_8.l0;
        if (lifecycleOwner instanceof Fragment) {
            viewModelProviderOf = ViewModelProviders.of((Fragment) lifecycleOwner, factory);
        } else {
            if (!(lifecycleOwner instanceof FragmentActivity)) {
                return null;
            }
            viewModelProviderOf = ViewModelProviders.of((FragmentActivity) lifecycleOwner, factory);
        }
        if (viewModelProviderOf == null) {
            return null;
        }
        return viewModelProviderOf.get(JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l2).getName(), JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        ViewModelProvider viewModelProviderOf;
        final KClass kClass = (KClass) aLambdaS282S0300000_8.l1;
        ViewModelProvider.Factory factory = new ViewModelProvider.Factory() { // from class: X.0FZC
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass2, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass2, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(kClass.getClass().getSimpleName());
                sb.append(" should be created in the host before being used.");
                IMLog.i("activityViewModel", StringBuilderCache.release(sb));
                T tNewInstance = modelClass.newInstance();
                Intrinsics.checkNotNull(tNewInstance);
                return tNewInstance;
            }
        };
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS282S0300000_8.l0;
        if (lifecycleOwner instanceof Fragment) {
            viewModelProviderOf = ViewModelProviders.of((Fragment) lifecycleOwner, factory);
        } else {
            if (!(lifecycleOwner instanceof FragmentActivity)) {
                return null;
            }
            viewModelProviderOf = ViewModelProviders.of((FragmentActivity) lifecycleOwner, factory);
        }
        if (viewModelProviderOf == null) {
            return null;
        }
        return viewModelProviderOf.get(JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l2).getName(), JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        ViewModelProvider viewModelProviderOf;
        final KClass kClass = (KClass) aLambdaS282S0300000_8.l1;
        ViewModelProvider.Factory factory = new ViewModelProvider.Factory() { // from class: X.0FZD
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass2, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass2, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(kClass.getClass().getSimpleName());
                sb.append(" should be created in the host before being used.");
                IMLog.i("activityViewModel", StringBuilderCache.release(sb));
                T tNewInstance = modelClass.newInstance();
                Intrinsics.checkNotNull(tNewInstance);
                return tNewInstance;
            }
        };
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS282S0300000_8.l0;
        if (lifecycleOwner instanceof Fragment) {
            viewModelProviderOf = ViewModelProviders.of((Fragment) lifecycleOwner, factory);
        } else {
            if (!(lifecycleOwner instanceof FragmentActivity)) {
                return null;
            }
            viewModelProviderOf = ViewModelProviders.of((FragmentActivity) lifecycleOwner, factory);
        }
        if (viewModelProviderOf == null) {
            return null;
        }
        return viewModelProviderOf.get(JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l2).getName(), JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        ViewModelProvider viewModelProviderOf;
        final KClass kClass = (KClass) aLambdaS282S0300000_8.l1;
        ViewModelProvider.Factory factory = new ViewModelProvider.Factory() { // from class: X.0FZE
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass2, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass2, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(kClass.getClass().getSimpleName());
                sb.append(" should be created in the host before being used.");
                IMLog.i("activityViewModel", StringBuilderCache.release(sb));
                T tNewInstance = modelClass.newInstance();
                Intrinsics.checkNotNull(tNewInstance);
                return tNewInstance;
            }
        };
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS282S0300000_8.l0;
        if (lifecycleOwner instanceof Fragment) {
            viewModelProviderOf = ViewModelProviders.of((Fragment) lifecycleOwner, factory);
        } else {
            if (!(lifecycleOwner instanceof FragmentActivity)) {
                return null;
            }
            viewModelProviderOf = ViewModelProviders.of((FragmentActivity) lifecycleOwner, factory);
        }
        if (viewModelProviderOf == null) {
            return null;
        }
        return viewModelProviderOf.get(JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l2).getName(), JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        ViewModelProvider viewModelProviderOf;
        final KClass kClass = (KClass) aLambdaS282S0300000_8.l1;
        ViewModelProvider.Factory factory = new ViewModelProvider.Factory() { // from class: X.0FZF
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass2, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass2, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(kClass.getClass().getSimpleName());
                sb.append(" should be created in the host before being used.");
                IMLog.i("activityViewModel", StringBuilderCache.release(sb));
                T tNewInstance = modelClass.newInstance();
                Intrinsics.checkNotNull(tNewInstance);
                return tNewInstance;
            }
        };
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS282S0300000_8.l0;
        if (lifecycleOwner instanceof Fragment) {
            viewModelProviderOf = ViewModelProviders.of((Fragment) lifecycleOwner, factory);
        } else {
            if (!(lifecycleOwner instanceof FragmentActivity)) {
                return null;
            }
            viewModelProviderOf = ViewModelProviders.of((FragmentActivity) lifecycleOwner, factory);
        }
        if (viewModelProviderOf == null) {
            return null;
        }
        return viewModelProviderOf.get(JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l2).getName(), JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        ViewModelProvider viewModelProviderOf;
        final KClass kClass = (KClass) aLambdaS282S0300000_8.l1;
        ViewModelProvider.Factory factory = new ViewModelProvider.Factory() { // from class: X.0FZG
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass2, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass2, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(kClass.getClass().getSimpleName());
                sb.append(" should be created in the host before being used.");
                IMLog.i("activityViewModel", StringBuilderCache.release(sb));
                T tNewInstance = modelClass.newInstance();
                Intrinsics.checkNotNull(tNewInstance);
                return tNewInstance;
            }
        };
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS282S0300000_8.l0;
        if (lifecycleOwner instanceof Fragment) {
            viewModelProviderOf = ViewModelProviders.of((Fragment) lifecycleOwner, factory);
        } else {
            if (!(lifecycleOwner instanceof FragmentActivity)) {
                return null;
            }
            viewModelProviderOf = ViewModelProviders.of((FragmentActivity) lifecycleOwner, factory);
        }
        if (viewModelProviderOf == null) {
            return null;
        }
        return viewModelProviderOf.get(JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l2).getName(), JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        ViewModelProvider viewModelProviderOf;
        final KClass kClass = (KClass) aLambdaS282S0300000_8.l1;
        ViewModelProvider.Factory factory = new ViewModelProvider.Factory() { // from class: X.0FZH
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass2, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass2, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(kClass.getClass().getSimpleName());
                sb.append(" should be created in the host before being used.");
                IMLog.i("activityViewModel", StringBuilderCache.release(sb));
                T tNewInstance = modelClass.newInstance();
                Intrinsics.checkNotNull(tNewInstance);
                return tNewInstance;
            }
        };
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS282S0300000_8.l0;
        if (lifecycleOwner instanceof Fragment) {
            viewModelProviderOf = ViewModelProviders.of((Fragment) lifecycleOwner, factory);
        } else {
            if (!(lifecycleOwner instanceof FragmentActivity)) {
                return null;
            }
            viewModelProviderOf = ViewModelProviders.of((FragmentActivity) lifecycleOwner, factory);
        }
        if (viewModelProviderOf == null) {
            return null;
        }
        return viewModelProviderOf.get(JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l2).getName(), JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        ViewModelProvider viewModelProviderOf;
        final KClass kClass = (KClass) aLambdaS282S0300000_8.l1;
        ViewModelProvider.Factory factory = new ViewModelProvider.Factory() { // from class: X.0FZI
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass2, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass2, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(kClass.getClass().getSimpleName());
                sb.append(" should be created in the host before being used.");
                IMLog.i("activityViewModel", StringBuilderCache.release(sb));
                T tNewInstance = modelClass.newInstance();
                Intrinsics.checkNotNull(tNewInstance);
                return tNewInstance;
            }
        };
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS282S0300000_8.l0;
        if (lifecycleOwner instanceof Fragment) {
            viewModelProviderOf = ViewModelProviders.of((Fragment) lifecycleOwner, factory);
        } else {
            if (!(lifecycleOwner instanceof FragmentActivity)) {
                return null;
            }
            viewModelProviderOf = ViewModelProviders.of((FragmentActivity) lifecycleOwner, factory);
        }
        if (viewModelProviderOf == null) {
            return null;
        }
        return viewModelProviderOf.get(JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l2).getName(), JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        ViewModelProvider viewModelProviderOf;
        final KClass kClass = (KClass) aLambdaS282S0300000_8.l1;
        ViewModelProvider.Factory factory = new ViewModelProvider.Factory() { // from class: X.0FZJ
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass2, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass2, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(kClass.getClass().getSimpleName());
                sb.append(" should be created in the host before being used.");
                IMLog.i("activityViewModel", StringBuilderCache.release(sb));
                T tNewInstance = modelClass.newInstance();
                Intrinsics.checkNotNull(tNewInstance);
                return tNewInstance;
            }
        };
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS282S0300000_8.l0;
        if (lifecycleOwner instanceof Fragment) {
            viewModelProviderOf = ViewModelProviders.of((Fragment) lifecycleOwner, factory);
        } else {
            if (!(lifecycleOwner instanceof FragmentActivity)) {
                return null;
            }
            viewModelProviderOf = ViewModelProviders.of((FragmentActivity) lifecycleOwner, factory);
        }
        if (viewModelProviderOf == null) {
            return null;
        }
        return viewModelProviderOf.get(JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l2).getName(), JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        ((AbstractComposeView) aLambdaS282S0300000_8.l2).removeOnAttachStateChangeListener((ViewOnAttachStateChangeListenerC393360FNr) aLambdaS282S0300000_8.l0);
        AbstractComposeView abstractComposeView = (AbstractComposeView) aLambdaS282S0300000_8.l2;
        InterfaceC393410FNw listener = (InterfaceC393410FNw) aLambdaS282S0300000_8.l1;
        Intrinsics.checkNotNullParameter(abstractComposeView, "<this>");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C393380FNt c393380FNt = (C393380FNt) abstractComposeView.getTag(R.id.uas);
        if (c393380FNt == null) {
            c393380FNt = new C393380FNt();
            abstractComposeView.setTag(R.id.uas, c393380FNt);
        }
        c393380FNt.LIZ.remove(listener);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        ViewModelProvider viewModelProviderOf;
        final KClass kClass = (KClass) aLambdaS282S0300000_8.l1;
        ViewModelProvider.Factory factory = new ViewModelProvider.Factory() { // from class: X.0FZK
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass2, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass2, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(kClass.getClass().getSimpleName());
                sb.append(" should be created in the host before being used.");
                IMLog.i("activityViewModel", StringBuilderCache.release(sb));
                T tNewInstance = modelClass.newInstance();
                Intrinsics.checkNotNull(tNewInstance);
                return tNewInstance;
            }
        };
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS282S0300000_8.l0;
        if (lifecycleOwner instanceof Fragment) {
            viewModelProviderOf = ViewModelProviders.of((Fragment) lifecycleOwner, factory);
        } else {
            if (!(lifecycleOwner instanceof FragmentActivity)) {
                return null;
            }
            viewModelProviderOf = ViewModelProviders.of((FragmentActivity) lifecycleOwner, factory);
        }
        if (viewModelProviderOf == null) {
            return null;
        }
        return viewModelProviderOf.get(JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l2).getName(), JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        ViewModelProvider viewModelProviderOf;
        final KClass kClass = (KClass) aLambdaS282S0300000_8.l1;
        ViewModelProvider.Factory factory = new ViewModelProvider.Factory() { // from class: X.0FZL
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass2, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass2, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(kClass.getClass().getSimpleName());
                sb.append(" should be created in the host before being used.");
                IMLog.i("activityViewModel", StringBuilderCache.release(sb));
                T tNewInstance = modelClass.newInstance();
                Intrinsics.checkNotNull(tNewInstance);
                return tNewInstance;
            }
        };
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS282S0300000_8.l0;
        if (lifecycleOwner instanceof Fragment) {
            viewModelProviderOf = ViewModelProviders.of((Fragment) lifecycleOwner, factory);
        } else {
            if (!(lifecycleOwner instanceof FragmentActivity)) {
                return null;
            }
            viewModelProviderOf = ViewModelProviders.of((FragmentActivity) lifecycleOwner, factory);
        }
        if (viewModelProviderOf == null) {
            return null;
        }
        return viewModelProviderOf.get(JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l2).getName(), JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        ViewModelProvider viewModelProviderOf;
        final KClass kClass = (KClass) aLambdaS282S0300000_8.l1;
        ViewModelProvider.Factory factory = new ViewModelProvider.Factory() { // from class: X.0FZM
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass2, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass2, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(kClass.getClass().getSimpleName());
                sb.append(" should be created in the host before being used.");
                IMLog.i("activityViewModel", StringBuilderCache.release(sb));
                T tNewInstance = modelClass.newInstance();
                Intrinsics.checkNotNull(tNewInstance);
                return tNewInstance;
            }
        };
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS282S0300000_8.l0;
        if (lifecycleOwner instanceof Fragment) {
            viewModelProviderOf = ViewModelProviders.of((Fragment) lifecycleOwner, factory);
        } else {
            if (!(lifecycleOwner instanceof FragmentActivity)) {
                return null;
            }
            viewModelProviderOf = ViewModelProviders.of((FragmentActivity) lifecycleOwner, factory);
        }
        if (viewModelProviderOf == null) {
            return null;
        }
        return viewModelProviderOf.get(JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l2).getName(), JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        ViewModelProvider viewModelProviderOf;
        final KClass kClass = (KClass) aLambdaS282S0300000_8.l1;
        ViewModelProvider.Factory factory = new ViewModelProvider.Factory() { // from class: X.0FZN
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass2, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass2, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(kClass.getClass().getSimpleName());
                sb.append(" should be created in the host before being used.");
                IMLog.i("activityViewModel", StringBuilderCache.release(sb));
                T tNewInstance = modelClass.newInstance();
                Intrinsics.checkNotNull(tNewInstance);
                return tNewInstance;
            }
        };
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS282S0300000_8.l0;
        if (lifecycleOwner instanceof Fragment) {
            viewModelProviderOf = ViewModelProviders.of((Fragment) lifecycleOwner, factory);
        } else {
            if (!(lifecycleOwner instanceof FragmentActivity)) {
                return null;
            }
            viewModelProviderOf = ViewModelProviders.of((FragmentActivity) lifecycleOwner, factory);
        }
        if (viewModelProviderOf == null) {
            return null;
        }
        return viewModelProviderOf.get(JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l2).getName(), JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        ViewModelProvider viewModelProviderOf;
        final KClass kClass = (KClass) aLambdaS282S0300000_8.l1;
        ViewModelProvider.Factory factory = new ViewModelProvider.Factory() { // from class: X.0FZO
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass2, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass2, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(kClass.getClass().getSimpleName());
                sb.append(" should be created in the host before being used.");
                IMLog.i("activityViewModel", StringBuilderCache.release(sb));
                T tNewInstance = modelClass.newInstance();
                Intrinsics.checkNotNull(tNewInstance);
                return tNewInstance;
            }
        };
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS282S0300000_8.l0;
        if (lifecycleOwner instanceof Fragment) {
            viewModelProviderOf = ViewModelProviders.of((Fragment) lifecycleOwner, factory);
        } else {
            if (!(lifecycleOwner instanceof FragmentActivity)) {
                return null;
            }
            viewModelProviderOf = ViewModelProviders.of((FragmentActivity) lifecycleOwner, factory);
        }
        if (viewModelProviderOf == null) {
            return null;
        }
        return viewModelProviderOf.get(JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l2).getName(), JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        ViewModelProvider viewModelProviderOf;
        final KClass kClass = (KClass) aLambdaS282S0300000_8.l1;
        ViewModelProvider.Factory factory = new ViewModelProvider.Factory() { // from class: X.0FZP
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass2, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass2, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(kClass.getClass().getSimpleName());
                sb.append(" should be created in the host before being used.");
                IMLog.i("activityViewModel", StringBuilderCache.release(sb));
                T tNewInstance = modelClass.newInstance();
                Intrinsics.checkNotNull(tNewInstance);
                return tNewInstance;
            }
        };
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS282S0300000_8.l0;
        if (lifecycleOwner instanceof Fragment) {
            viewModelProviderOf = ViewModelProviders.of((Fragment) lifecycleOwner, factory);
        } else {
            if (!(lifecycleOwner instanceof FragmentActivity)) {
                return null;
            }
            viewModelProviderOf = ViewModelProviders.of((FragmentActivity) lifecycleOwner, factory);
        }
        if (viewModelProviderOf == null) {
            return null;
        }
        return viewModelProviderOf.get(JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l2).getName(), JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        ViewModelProvider viewModelProviderOf;
        final KClass kClass = (KClass) aLambdaS282S0300000_8.l1;
        ViewModelProvider.Factory factory = new ViewModelProvider.Factory() { // from class: X.0FZQ
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass2, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass2, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(kClass.getClass().getSimpleName());
                sb.append(" should be created in the host before being used.");
                IMLog.i("activityViewModel", StringBuilderCache.release(sb));
                T tNewInstance = modelClass.newInstance();
                Intrinsics.checkNotNull(tNewInstance);
                return tNewInstance;
            }
        };
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS282S0300000_8.l0;
        if (lifecycleOwner instanceof Fragment) {
            viewModelProviderOf = ViewModelProviders.of((Fragment) lifecycleOwner, factory);
        } else {
            if (!(lifecycleOwner instanceof FragmentActivity)) {
                return null;
            }
            viewModelProviderOf = ViewModelProviders.of((FragmentActivity) lifecycleOwner, factory);
        }
        if (viewModelProviderOf == null) {
            return null;
        }
        return viewModelProviderOf.get(JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l2).getName(), JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        C378090ElI<Unit> c378090ElILJFF = ((C377700Ekf) aLambdaS282S0300000_8.l2).LJFF((C377860Ekv) aLambdaS282S0300000_8.l1);
        if (c378090ElILJFF == null) {
            return C377420EkD.LIZ(((C377700Ekf) aLambdaS282S0300000_8.l2).LJI().LIZLLL((AbstractC376660Eiz) aLambdaS282S0300000_8.l0, C377390EkA.LIZ((C377860Ekv) aLambdaS282S0300000_8.l1)));
        }
        return c378090ElILJFF;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        if (((List) aLambdaS282S0300000_8.l1).size() == ((List) aLambdaS282S0300000_8.l0).size()) {
            ((Function2) aLambdaS282S0300000_8.l2).invoke(ImageResizeState.COMPLETE, (List) aLambdaS282S0300000_8.l0);
        } else {
            ((Function2) aLambdaS282S0300000_8.l2).invoke(ImageResizeState.ERROR, (List) aLambdaS282S0300000_8.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        boolean zLJFF = ((MemoryAndDbWriteOperate) aLambdaS282S0300000_8.l2).LIZLLL.LJFF((List) aLambdaS282S0300000_8.l0, (C378650EmC) aLambdaS282S0300000_8.l1);
        if (!((List) aLambdaS282S0300000_8.l0).isEmpty()) {
            ((MemoryAndDbWriteOperate) aLambdaS282S0300000_8.l2).LIZIZ((List) aLambdaS282S0300000_8.l0, (C378650EmC) aLambdaS282S0300000_8.l1);
        }
        return Boolean.valueOf(zLJFF);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        ViewModelProvider viewModelProviderOf;
        final KClass kClass = (KClass) aLambdaS282S0300000_8.l1;
        ViewModelProvider.Factory factory = new ViewModelProvider.Factory() { // from class: X.0FZR
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass2, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass2, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(kClass.getClass().getSimpleName());
                sb.append(" should be created in the host before being used.");
                IMLog.i("activityViewModel", StringBuilderCache.release(sb));
                T tNewInstance = modelClass.newInstance();
                Intrinsics.checkNotNull(tNewInstance);
                return tNewInstance;
            }
        };
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS282S0300000_8.l0;
        if (lifecycleOwner instanceof Fragment) {
            viewModelProviderOf = ViewModelProviders.of((Fragment) lifecycleOwner, factory);
        } else {
            if (!(lifecycleOwner instanceof FragmentActivity)) {
                return null;
            }
            viewModelProviderOf = ViewModelProviders.of((FragmentActivity) lifecycleOwner, factory);
        }
        if (viewModelProviderOf == null) {
            return null;
        }
        return viewModelProviderOf.get(JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l2).getName(), JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        C378650EmC c378650EmC = new C378650EmC(SyncSampleEntry.TYPE, LocalizeDataNetScene.FullSync, (List) aLambdaS282S0300000_8.l0);
        InterfaceC379770Eo0 interfaceC379770Eo0LIZLLL = ((InterfaceC379550Ene) aLambdaS282S0300000_8.l2).LIZLLL("");
        List listEmptyList = (List) aLambdaS282S0300000_8.l1;
        if (!(listEmptyList instanceof List) || listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return Boolean.valueOf(interfaceC379770Eo0LIZLLL.LIZJ(listEmptyList, c378650EmC));
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        C378650EmC c378650EmC = new C378650EmC(SyncSampleEntry.TYPE, LocalizeDataNetScene.IncreaseSync, (List) aLambdaS282S0300000_8.l0);
        InterfaceC379770Eo0 interfaceC379770Eo0LIZLLL = ((InterfaceC379550Ene) aLambdaS282S0300000_8.l2).LIZLLL("");
        List listEmptyList = (List) aLambdaS282S0300000_8.l1;
        if (!(listEmptyList instanceof List) || listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return Boolean.valueOf(interfaceC379770Eo0LIZLLL.LJFF(listEmptyList, c378650EmC));
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        C378650EmC c378650EmC = new C378650EmC(SyncSampleEntry.TYPE, LocalizeDataNetScene.IncreaseSync, (List) aLambdaS282S0300000_8.l0);
        InterfaceC379770Eo0 interfaceC379770Eo0LIZLLL = ((InterfaceC379550Ene) aLambdaS282S0300000_8.l2).LIZLLL("");
        List listEmptyList = (List) aLambdaS282S0300000_8.l1;
        if (!(listEmptyList instanceof List) || listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return Boolean.valueOf(interfaceC379770Eo0LIZLLL.LIZJ(listEmptyList, c378650EmC));
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        ViewModelProvider viewModelProviderOf;
        final KClass kClass = (KClass) aLambdaS282S0300000_8.l1;
        ViewModelProvider.Factory factory = new ViewModelProvider.Factory() { // from class: X.0FZS
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass2, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass2, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(kClass.getClass().getSimpleName());
                sb.append(" should be created in the host before being used.");
                IMLog.i("activityViewModel", StringBuilderCache.release(sb));
                T tNewInstance = modelClass.newInstance();
                Intrinsics.checkNotNull(tNewInstance);
                return tNewInstance;
            }
        };
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS282S0300000_8.l0;
        if (lifecycleOwner instanceof Fragment) {
            viewModelProviderOf = ViewModelProviders.of((Fragment) lifecycleOwner, factory);
        } else {
            if (!(lifecycleOwner instanceof FragmentActivity)) {
                return null;
            }
            viewModelProviderOf = ViewModelProviders.of((FragmentActivity) lifecycleOwner, factory);
        }
        if (viewModelProviderOf == null) {
            return null;
        }
        return viewModelProviderOf.get(JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l2).getName(), JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        ViewModelProvider viewModelProviderOf;
        final KClass kClass = (KClass) aLambdaS282S0300000_8.l1;
        ViewModelProvider.Factory factory = new ViewModelProvider.Factory() { // from class: X.0FZT
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass2, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass2, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(kClass.getClass().getSimpleName());
                sb.append(" should be created in the host before being used.");
                IMLog.i("activityViewModel", StringBuilderCache.release(sb));
                T tNewInstance = modelClass.newInstance();
                Intrinsics.checkNotNull(tNewInstance);
                return tNewInstance;
            }
        };
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS282S0300000_8.l0;
        if (lifecycleOwner instanceof Fragment) {
            viewModelProviderOf = ViewModelProviders.of((Fragment) lifecycleOwner, factory);
        } else {
            if (!(lifecycleOwner instanceof FragmentActivity)) {
                return null;
            }
            viewModelProviderOf = ViewModelProviders.of((FragmentActivity) lifecycleOwner, factory);
        }
        if (viewModelProviderOf == null) {
            return null;
        }
        return viewModelProviderOf.get(JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l2).getName(), JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        ViewModelProvider viewModelProviderOf;
        final KClass kClass = (KClass) aLambdaS282S0300000_8.l1;
        ViewModelProvider.Factory factory = new ViewModelProvider.Factory() { // from class: X.0FZ7
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass2, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass2, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(kClass.getClass().getSimpleName());
                sb.append(" should be created in the host before being used.");
                IMLog.i("activityViewModel", StringBuilderCache.release(sb));
                T tNewInstance = modelClass.newInstance();
                Intrinsics.checkNotNull(tNewInstance);
                return tNewInstance;
            }
        };
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS282S0300000_8.l0;
        if (lifecycleOwner instanceof Fragment) {
            viewModelProviderOf = ViewModelProviders.of((Fragment) lifecycleOwner, factory);
        } else {
            if (!(lifecycleOwner instanceof FragmentActivity)) {
                return null;
            }
            viewModelProviderOf = ViewModelProviders.of((FragmentActivity) lifecycleOwner, factory);
        }
        if (viewModelProviderOf == null) {
            return null;
        }
        return viewModelProviderOf.get(JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l2).getName(), JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        List<String> list = ((HuolongguoCreateGroupMemberFragment) aLambdaS282S0300000_8.l2).f10853Y;
        if (list != null) {
            Map map = (Map) aLambdaS282S0300000_8.l1;
            List list2 = (List) aLambdaS282S0300000_8.l0;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Object obj = map.get(it.next());
                if (obj != null) {
                    list2.add(obj);
                }
            }
        }
        ((HuolongguoCreateGroupMemberFragment) aLambdaS282S0300000_8.l2).UV().U = (List) aLambdaS282S0300000_8.l0;
        ((HuolongguoCreateGroupMemberFragment) aLambdaS282S0300000_8.l2).UV().V0 = false;
        C396870FaU c396870FaU = ((HuolongguoCreateGroupMemberFragment) aLambdaS282S0300000_8.l2).UV().b1;
        if (c396870FaU != null) {
            RelationMemberListViewModel relationMemberListViewModelUV = ((HuolongguoCreateGroupMemberFragment) aLambdaS282S0300000_8.l2).UV();
            List<IMContact> arrayList = c396870FaU.LIZ;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            relationMemberListViewModelUV.CO(arrayList, c396870FaU.LIZIZ);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        int iLJIIJJI;
        C377810Ekq c377810Ekq = (C377810Ekq) aLambdaS282S0300000_8.l1;
        InterfaceC376690Ej2 interfaceC376690Ej2 = c377810Ekq.LIZIZ;
        Expression expression = null;
        if (c377810Ekq.LIZ) {
            iLJIIJJI = ((WCDBTableDao) aLambdaS282S0300000_8.l2).LJIIJJI(null);
        } else if (interfaceC376690Ej2 != null) {
            ?? LIZ = C381070Eq6.LIZ(interfaceC376690Ej2);
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS282S0300000_8.l0;
            if (Result.m1873isSuccessimpl(LIZ)) {
                objectRef.element = LIZ;
            }
            if (!Result.m1872isFailureimpl(LIZ)) {
                WCDBTableDao wCDBTableDao = (WCDBTableDao) aLambdaS282S0300000_8.l2;
                if (!Result.m1872isFailureimpl(LIZ)) {
                    expression = LIZ;
                }
                iLJIIJJI = wCDBTableDao.LJIIJJI(expression);
            } else {
                throw new RuntimeException("CompareConditionTransfer failed");
            }
        } else {
            throw new RuntimeException("invalid param, condition null");
        }
        return Integer.valueOf(iLJIIJJI);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        C377810Ekq c377810Ekq = (C377810Ekq) aLambdaS282S0300000_8.l1;
        InterfaceC376690Ej2 interfaceC376690Ej2 = c377810Ekq.LIZIZ;
        if (c377810Ekq.LIZ) {
            ((WCDBTableDao) aLambdaS282S0300000_8.l2).LJIIJ().deleteObjects();
        } else if (interfaceC376690Ej2 != null) {
            ?? LIZ = C381070Eq6.LIZ(interfaceC376690Ej2);
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS282S0300000_8.l0;
            if (Result.m1873isSuccessimpl(LIZ)) {
                objectRef.element = LIZ;
            }
            if (!Result.m1872isFailureimpl(LIZ)) {
                Table tableLJIIJ = ((WCDBTableDao) aLambdaS282S0300000_8.l2).LJIIJ();
                boolean zM1872isFailureimpl = Result.m1872isFailureimpl(LIZ);
                Expression expression = LIZ;
                if (zM1872isFailureimpl) {
                    expression = null;
                }
                tableLJIIJ.deleteObjects(expression);
            } else {
                throw new RuntimeException("CompareConditionTransfer failed");
            }
        } else {
            throw new RuntimeException("invalid param, condition null");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        C377810Ekq c377810EkqLIZIZ;
        if (((C377860Ekv) aLambdaS282S0300000_8.l1).LIZIZ != ReadStrategy.IgnoreSyncState && !C376850EjI.LIZIZ(C376910EjO.LIZ(((TableReader) aLambdaS282S0300000_8.l2).LIZ))) {
            return C377370Ek8.LIZ(new LocalizeException("not sync", 1));
        }
        InterfaceC376690Ej2 interfaceC376690Ej2 = (InterfaceC376690Ej2) aLambdaS282S0300000_8.l0;
        if (interfaceC376690Ej2 == null) {
            c377810EkqLIZIZ = C377590EkU.LIZ();
        } else {
            c377810EkqLIZIZ = C377590EkU.LIZIZ(interfaceC376690Ej2);
        }
        return C377420EkD.LIZ(C376900EjN.LIZ(((TableReader) aLambdaS282S0300000_8.l2).LIZ).LIZLLL().LJ(c377810EkqLIZIZ, C377390EkA.LIZ((C377860Ekv) aLambdaS282S0300000_8.l1)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        boolean zLIZ = ((MemoryAndDbWriteOperate) aLambdaS282S0300000_8.l2).LIZLLL.LIZ((List) aLambdaS282S0300000_8.l0);
        if (!((List) aLambdaS282S0300000_8.l0).isEmpty()) {
            PublishSubject<C379650Eno> publishSubject = TableUnifyStateManager.LIZ;
            TableUnifyStateManager.LIZ(((MemoryAndDbWriteOperate) aLambdaS282S0300000_8.l2).LIZIZ.getApiTable(), new ALambdaS282S0300000_8((MemoryAndDbWriteOperate) aLambdaS282S0300000_8.l2, (List) aLambdaS282S0300000_8.l0, (C378650EmC) aLambdaS282S0300000_8.l1, (C378650EmC) 49));
        }
        return Boolean.valueOf(zLIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        ViewModelProvider viewModelProviderOf;
        String name;
        final KClass kClass = (KClass) aLambdaS282S0300000_8.l2;
        ViewModelProvider.Factory factory = new ViewModelProvider.Factory() { // from class: X.0FZU
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass2, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass2, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) throws IllegalAccessException, InstantiationException {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(kClass.getClass().getSimpleName());
                sb.append(" should be created in the host before being used.");
                IMLog.i("activityViewModel", StringBuilderCache.release(sb));
                T tNewInstance = modelClass.newInstance();
                Intrinsics.checkNotNull(tNewInstance);
                return tNewInstance;
            }
        };
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aLambdaS282S0300000_8.l1;
        if (lifecycleOwner instanceof Fragment) {
            viewModelProviderOf = ViewModelProviders.of((Fragment) lifecycleOwner, factory);
        } else {
            if (!(lifecycleOwner instanceof FragmentActivity)) {
                return null;
            }
            viewModelProviderOf = ViewModelProviders.of((FragmentActivity) lifecycleOwner, factory);
        }
        if (viewModelProviderOf == null) {
            return null;
        }
        if (((Fragment) aLambdaS282S0300000_8.l0) instanceof GroupSpeakableMemberSelectFragment) {
            name = C0FE9.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        } else {
            name = GroupMemberListViewModel.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        }
        return viewModelProviderOf.get(name, JvmClassMappingKt.getJavaClass((KClass) aLambdaS282S0300000_8.l2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = LayoutNodeLayoutDelegate.this;
        int i = 0;
        layoutNodeLayoutDelegate.LJIIIZ = 0;
        C392820FLp<LayoutNode> c392820FLpLJJIII = layoutNodeLayoutDelegate.LIZ.LJJIII();
        int i2 = c392820FLpLJJIII.c;
        if (i2 > 0) {
            LayoutNode[] layoutNodeArr = c392820FLpLJJIII.a;
            int i3 = 0;
            do {
                LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = layoutNodeArr[i3].y.LJIILL;
                Intrinsics.checkNotNull(lookaheadPassDelegate);
                lookaheadPassDelegate.g = lookaheadPassDelegate.h;
                lookaheadPassDelegate.h = UserPublishActiveness.INVALID_VALUE;
                if (lookaheadPassDelegate.i == LayoutNode.UsageByParent.InLayoutBlock) {
                    lookaheadPassDelegate.i = LayoutNode.UsageByParent.NotUsed;
                }
                i3++;
            } while (i3 < i2);
        }
        ((LayoutNodeLayoutDelegate.LookaheadPassDelegate) aLambdaS282S0300000_8.l1).LJJIJL(AFLambdaS360S0000000_8.get$arr$(67));
        C0FHG c0fhg = ((LayoutNodeLayoutDelegate.LookaheadPassDelegate) aLambdaS282S0300000_8.l1).LJJJJI().I;
        if (c0fhg != null) {
            boolean z = c0fhg.g;
            List<LayoutNode> listLJIJI = ((LayoutNodeLayoutDelegate) aLambdaS282S0300000_8.l2).LIZ.LJIJI();
            int size = listLJIJI.size();
            for (int i4 = 0; i4 < size; i4++) {
                C0FHG c0fhgLJLJJL = listLJIJI.get(i4).x.LIZJ.LJLJJL();
                if (c0fhgLJLJJL != null) {
                    c0fhgLJLJJL.g = z;
                }
            }
        }
        ((C0FHG) aLambdaS282S0300000_8.l0).LJJLIIIIJ().LJFF();
        if (((LayoutNodeLayoutDelegate.LookaheadPassDelegate) aLambdaS282S0300000_8.l1).LJJJJI().I != null) {
            List<LayoutNode> listLJIJI2 = ((LayoutNodeLayoutDelegate) aLambdaS282S0300000_8.l2).LIZ.LJIJI();
            int size2 = listLJIJI2.size();
            for (int i5 = 0; i5 < size2; i5++) {
                C0FHG c0fhgLJLJJL2 = listLJIJI2.get(i5).x.LIZJ.LJLJJL();
                if (c0fhgLJLJJL2 != null) {
                    c0fhgLJLJJL2.g = false;
                }
            }
        }
        C392820FLp<LayoutNode> c392820FLpLJJIII2 = LayoutNodeLayoutDelegate.this.LIZ.LJJIII();
        int i6 = c392820FLpLJJIII2.c;
        if (i6 > 0) {
            LayoutNode[] layoutNodeArr2 = c392820FLpLJJIII2.a;
            do {
                LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate2 = layoutNodeArr2[i].y.LJIILL;
                Intrinsics.checkNotNull(lookaheadPassDelegate2);
                int i7 = lookaheadPassDelegate2.g;
                int i8 = lookaheadPassDelegate2.h;
                if (i7 != i8 && i8 == Integer.MAX_VALUE) {
                    lookaheadPassDelegate2.LJJJLZIJ();
                }
                i++;
            } while (i < i6);
        }
        ((LayoutNodeLayoutDelegate.LookaheadPassDelegate) aLambdaS282S0300000_8.l1).LJJIJL(AFLambdaS360S0000000_8.get$arr$(68));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        IImShareService shareService;
        C0FQH c0fqh = (C0FQH) aLambdaS282S0300000_8.l0;
        int size = ((List) aLambdaS282S0300000_8.l1).size();
        c0fqh.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() - c0fqh.LIZJ;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIJJLI(jCurrentTimeMillis, "time");
        long j = c0fqh.LIZLLL;
        if (j > 0) {
            c1849320y7D.LJIJJLI(j - c0fqh.LIZJ, "handle_data_time");
        }
        c1849320y7D.LJJIFFI("tag", c0fqh.LIZ);
        c1849320y7D.LJJIFFI("source", c0fqh.LIZIZ);
        c1849320y7D.LJIL(size, "count");
        c1849320y7D.LJI(Boolean.valueOf(C0FQI.LIZ), "is_first");
        c1849320y7D.LJIIZILJ(c0fqh.LJ);
        final Map<String, String> mapBuilder = c1849320y7D.builder();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load share imcontact info:");
        sb.append(mapBuilder);
        IMLog.i(StringBuilderCache.release(sb));
        ImTask.callInBackground("LoadTimeMonitor_stopRecord", new Callable() { // from class: X.01yx
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C1866710yZG.LJFF("rd_load_relation_time", mapBuilder);
                return Unit.INSTANCE;
            }
        });
        C0FQI.LIZ = false;
        IIMInternalService iIMInternalService = IMInternalProxy.get();
        if (iIMInternalService != null && (shareService = iIMInternalService.getShareService()) != null) {
            shareService.LJIIJJI();
        }
        ((Function1) aLambdaS282S0300000_8.l2).invoke((List) aLambdaS282S0300000_8.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [T, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        C377810Ekq c377810Ekq = (C377810Ekq) aLambdaS282S0300000_8.l1;
        InterfaceC376690Ej2 interfaceC376690Ej2 = c377810Ekq.LIZIZ;
        C378260ElZ c378260ElZ = c377810Ekq.LIZJ;
        if (c377810Ekq.LIZ) {
            if (c378260ElZ == null) {
                return ((WCDBTableDao) aLambdaS282S0300000_8.l2).LJIIJ().getAllObjects();
            }
            Select<T> selectPrepareSelect = ((WCDBTableDao) aLambdaS282S0300000_8.l2).LJIIJ().prepareSelect();
            Field[] fieldArrAllBindingFields = ((WCDBTableDao) aLambdaS282S0300000_8.l2).LJIIJ().getBinding().allBindingFields();
            selectPrepareSelect.select((Field[]) Arrays.copyOf(fieldArrAllBindingFields, fieldArrAllBindingFields.length));
            C381810ErI.LIZ(selectPrepareSelect, c378260ElZ);
            return selectPrepareSelect.allObjects();
        }
        if (interfaceC376690Ej2 != null) {
            ?? LIZ = C381070Eq6.LIZ(interfaceC376690Ej2);
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS282S0300000_8.l0;
            if (Result.m1873isSuccessimpl(LIZ)) {
                objectRef.element = LIZ;
            }
            if (!Result.m1872isFailureimpl(LIZ)) {
                if (((C377810Ekq) aLambdaS282S0300000_8.l1).LIZJ == null) {
                    Table tableLJIIJ = ((WCDBTableDao) aLambdaS282S0300000_8.l2).LJIIJ();
                    boolean zM1872isFailureimpl = Result.m1872isFailureimpl(LIZ);
                    Expression expression = LIZ;
                    if (zM1872isFailureimpl) {
                        expression = null;
                    }
                    return tableLJIIJ.getAllObjects(expression);
                }
                Select<T> selectPrepareSelect2 = ((WCDBTableDao) aLambdaS282S0300000_8.l2).LJIIJ().prepareSelect();
                Field[] fieldArrAllBindingFields2 = ((WCDBTableDao) aLambdaS282S0300000_8.l2).LJIIJ().getBinding().allBindingFields();
                selectPrepareSelect2.select((Field[]) Arrays.copyOf(fieldArrAllBindingFields2, fieldArrAllBindingFields2.length));
                boolean zM1872isFailureimpl2 = Result.m1872isFailureimpl(LIZ);
                Expression expression2 = LIZ;
                if (zM1872isFailureimpl2) {
                    expression2 = null;
                }
                selectPrepareSelect2.where(expression2);
                C381810ErI.LIZ(selectPrepareSelect2, c378260ElZ);
                return selectPrepareSelect2.allObjects();
            }
            throw new RuntimeException("CompareConditionTransfer failed");
        }
        throw new RuntimeException("invalid param, condition null");
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS282S0300000_8 aLambdaS282S0300000_8) {
        Object objCreateFailure;
        Object obj;
        LocalizeDbException localizeDbException;
        C377670Ekc<?> c377670EkcLIZ;
        StorageOperateParam operateParam = C377390EkA.LIZ((C377860Ekv) aLambdaS282S0300000_8.l0);
        String uid = ((C377690Eke) aLambdaS282S0300000_8.l2).LIZ;
        C380870Epm sqlBuilder = (C380870Epm) aLambdaS282S0300000_8.l1;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(operateParam, "operateParam");
        Intrinsics.checkNotNullParameter(sqlBuilder, "sqlBuilder");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String strLIZ = sqlBuilder.LIZ();
        StorageActionLog storageActionLog = new StorageActionLog(DbOperateMethod.QUERY_BY_SQL, "", operateParam);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sql: ");
        sb.append(strLIZ);
        storageActionLog.LJFF(StringBuilderCache.release(sb));
        storageActionLog.LIZLLL();
        try {
            objCreateFailure = LocalizeDbManager.LIZLLL(uid).LIZJ(strLIZ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.localize.co.sto1.db.StorageDbOperate", "getRowsFromDb", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            obj = null;
        } else {
            obj = objCreateFailure;
        }
        if (Result.m1873isSuccessimpl(objCreateFailure) && obj != null) {
            c377670EkcLIZ = C377820Ekr.LIZIZ(obj);
        } else {
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (!(thM1869exceptionOrNullimpl instanceof LocalizeDbException) || (localizeDbException = (LocalizeDbException) thM1869exceptionOrNullimpl) == null) {
                localizeDbException = new LocalizeDbException("Failed", 0);
            }
            c377670EkcLIZ = C377820Ekr.LIZ(localizeDbException);
            LocalizeLog.LIZ().LIZ(C376980EjV.LIZIZ, "getRowsFromDb failed, " + strLIZ + ", " + c377670EkcLIZ.LIZIZ());
        }
        storageActionLog.LIZJ(c377670EkcLIZ, null);
        Lazy<SecureRandom> lazy = DbSqlOperateMobBuilder.LJII;
        DbSqlOperateMobBuilder dbSqlOperateMobBuilder = new DbSqlOperateMobBuilder("", false);
        dbSqlOperateMobBuilder.LIZLLL = SystemClock.elapsedRealtime() - jElapsedRealtime;
        dbSqlOperateMobBuilder.LIZ(operateParam);
        dbSqlOperateMobBuilder.LIZJ = "read_multi_table_by_sql";
        ArrayList arrayList = new ArrayList();
        C380970Epw c380970Epw = sqlBuilder.LIZIZ;
        if (c380970Epw != null) {
            arrayList.add(c380970Epw.LIZ);
        }
        Iterator it = ((ArrayList) sqlBuilder.LIZJ).iterator();
        while (it.hasNext()) {
            arrayList.add(((C380970Epw) ((Pair) it.next()).getFirst()).LIZ);
        }
        dbSqlOperateMobBuilder.LJI = arrayList;
        dbSqlOperateMobBuilder.LIZIZ(c377670EkcLIZ);
        return C377420EkD.LIZ(c377670EkcLIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS282S0300000_8(C377700Ekf c377700Ekf, C377700Ekf<InterfaceC377530EkO> c377700Ekf2, C377860Ekv c377860Ekv, AbstractC376660Eiz abstractC376660Eiz) {
        super(0);
        this.$t = abstractC376660Eiz;
        this.l2 = c377700Ekf;
        this.l1 = c377700Ekf2;
        this.l0 = c377860Ekv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS282S0300000_8(BringIntoViewResponderNode bringIntoViewResponderNode, BringIntoViewResponderNode bringIntoViewResponderNode2, InterfaceC372210Ebo interfaceC372210Ebo, Function0<C370530EXw> function0) {
        super(0);
        this.$t = function0;
        this.l2 = bringIntoViewResponderNode;
        this.l1 = bringIntoViewResponderNode2;
        this.l0 = interfaceC372210Ebo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS282S0300000_8(List list, List<? extends BaseIdlModel> list2, InterfaceC379550Ene<?, ?> interfaceC379550Ene, List<? extends AbstractC380560EpH> list3) {
        super(0);
        this.$t = list3;
        this.l0 = list;
        this.l2 = list2;
        this.l1 = interfaceC379550Ene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS282S0300000_8(C377860Ekv c377860Ekv, C377690Eke c377690Eke, C380870Epm c380870Epm, int i) {
        super(0);
        this.$t = i;
        this.l0 = c377860Ekv;
        this.l2 = c377690Eke;
        this.l1 = c380870Epm;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS282S0300000_8(C0EV9 c0ev9, C0EV9<C387650F1s> c0ev92, LazyListState lazyListState, C0F10 c0f10) {
        super(0);
        this.$t = c0f10;
        this.l0 = c0ev9;
        this.l2 = c0ev92;
        this.l1 = lazyListState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS282S0300000_8(List list, List<MediaData> list2, List<VEFrame> list3, Function2<? super ImageResizeState, ? super List<? extends VEFrame>, Unit> function2) {
        super(0);
        this.$t = function2;
        this.l1 = list;
        this.l0 = list2;
        this.l2 = list3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS282S0300000_8(InterfaceC376930EjQ interfaceC376930EjQ, InterfaceC376930EjQ<V> interfaceC376930EjQ2, List<String> list, C377810Ekq c377810Ekq) {
        super(0);
        this.$t = c377810Ekq;
        this.l1 = interfaceC376930EjQ;
        this.l0 = interfaceC376930EjQ2;
        this.l2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS282S0300000_8(InterfaceC376930EjQ interfaceC376930EjQ, InterfaceC376930EjQ<V> interfaceC376930EjQ2, C377910El0 c377910El0, C377810Ekq c377810Ekq) {
        super(0);
        this.$t = c377810Ekq;
        this.l1 = interfaceC376930EjQ;
        this.l0 = interfaceC376930EjQ2;
        this.l2 = c377910El0;
    }
}
