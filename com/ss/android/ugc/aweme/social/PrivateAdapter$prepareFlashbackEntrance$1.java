package com.ss.android.ugc.aweme.social;

import X.C0JZ8;
import X.C1388100m7J;
import X.C1388180m7R;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.memories.FlashbackEntranceCategory;
import com.ss.android.ugc.aweme.memories.MemoriesEntranceType;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.ILocalMemoryHelper;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesThemeVideoService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.LocalMemoryInfo;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.FlashbackSchemaInfo;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesThemeVideoServerInfo;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.RemoteFlashbackEntranceInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.PrivateAdapter$prepareFlashbackEntrance$1", f = "PrivateAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class PrivateAdapter$prepareFlashbackEntrance$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function0<Unit> $onDone;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ PrivateAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivateAdapter$prepareFlashbackEntrance$1(PrivateAdapter privateAdapter, Function0<Unit> function0, Continuation<? super PrivateAdapter$prepareFlashbackEntrance$1> continuation) {
        super(2, continuation);
        this.this$0 = privateAdapter;
        this.$onDone = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PrivateAdapter$prepareFlashbackEntrance$1 privateAdapter$prepareFlashbackEntrance$1 = new PrivateAdapter$prepareFlashbackEntrance$1(this.this$0, this.$onDone, continuation);
        privateAdapter$prepareFlashbackEntrance$1.L$0 = obj;
        return privateAdapter$prepareFlashbackEntrance$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.social.PrivateAdapter$prepareFlashbackEntrance$1$1", f = "PrivateAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.social.PrivateAdapter$prepareFlashbackEntrance$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C1388180m7R $entranceData;
        public final /* synthetic */ Function0<Unit> $onDone;
        public int label;
        public final /* synthetic */ PrivateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PrivateAdapter privateAdapter, C1388180m7R c1388180m7R, Function0<Unit> function0, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = privateAdapter;
            this.$entranceData = c1388180m7R;
            this.$onDone = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$entranceData, this.$onDone, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            MemoriesEntranceType memoriesEntranceType;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                PrivateAdapter privateAdapter = this.this$0;
                C1388180m7R c1388180m7R = this.$entranceData;
                if (privateAdapter.B != null) {
                    if (c1388180m7R.LIZJ == FlashbackEntranceCategory.DEFAULT) {
                        z = true;
                        if (!C0JZ8.LIZIZ().needHidePromotePrivateFlashbackEntrance() && !C0JZ8.LIZ().checkLocalMemoryPermission(privateAdapter.B)) {
                            C0JZ8.LIZIZ().recordPrivateFlashEntranceShow();
                        }
                    } else {
                        z = false;
                    }
                    if (privateAdapter.E) {
                        memoriesEntranceType = MemoriesEntranceType.RECENT_DELETE;
                    } else {
                        memoriesEntranceType = MemoriesEntranceType.HEADER;
                    }
                    int iLLLZLZ = privateAdapter.LLLZLZ(memoriesEntranceType);
                    int iLLLZLZ2 = privateAdapter.LLLZLZ(MemoriesEntranceType.FLASHBACK);
                    if (iLLLZLZ2 == -1) {
                        int i = iLLLZLZ + 1;
                        privateAdapter.Q.add(i, c1388180m7R);
                        privateAdapter.notifyItemInserted(i);
                        RecyclerView recyclerView = privateAdapter.P;
                        if (recyclerView != null) {
                            recyclerView.scrollToPosition(0);
                        }
                    } else if (!Intrinsics.areEqual(privateAdapter.Q.get(iLLLZLZ2), c1388180m7R)) {
                        privateAdapter.Q.remove(iLLLZLZ2);
                        privateAdapter.Q.add(iLLLZLZ2, c1388180m7R);
                        privateAdapter.notifyItemRangeChanged(iLLLZLZ2, 1);
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("flashback_entrance_show", C1388100m7J.LIZ(!z, c1388180m7R.LJ, C0JZ8.LIZ().checkLocalMemoryPermission(privateAdapter.B), c1388180m7R).builder(), "com.ss.android.ugc.aweme.social.PrivateAdapter", "com.ss.android.ugc.aweme.social.PrivateAdapter", "showFlashbackEntrance", "(Lcom/ss/android/ugc/aweme/memories/FlashbackEntranceData;)V", "0");
                }
                this.$onDone.invoke();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ArrayList<MemoriesThemeVideoServerInfo> themeVideoInfo;
        FlashbackSchemaInfo flashbackSchemaInfo;
        boolean z;
        C1388180m7R c1388180m7R;
        List<MemoriesThemeVideoServerInfo> listEmptyList;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            RemoteFlashbackEntranceInfo remotePrivateFlashEntrance = C0JZ8.LIZIZ().getRemotePrivateFlashEntrance();
            IMemoriesThemeVideoService iMemoriesThemeVideoServiceThemeVideoService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().themeVideoService();
            if (remotePrivateFlashEntrance != null) {
                themeVideoInfo = remotePrivateFlashEntrance.getThemeVideoInfo();
            } else {
                themeVideoInfo = null;
            }
            List<MemoriesThemeVideoServerInfo> listPreFilterServerInfo = iMemoriesThemeVideoServiceThemeVideoService.preFilterServerInfo(themeVideoInfo);
            PrivateAdapter privateAdapter = this.this$0;
            FragmentActivity fragmentActivity = privateAdapter.B;
            privateAdapter.getClass();
            if (remotePrivateFlashEntrance == null) {
                LocalMemoryInfo localMemoryInfo = C0JZ8.LIZ().getLocalMemoryInfo(fragmentActivity);
                if (localMemoryInfo != null) {
                    c1388180m7R = new C1388180m7R(MemoriesEntranceType.FLASHBACK, localMemoryInfo.getCover(), FlashbackEntranceCategory.LOCAL_FLASHBACK, localMemoryInfo.getSchema(), localMemoryInfo.getVersion(), listPreFilterServerInfo);
                    BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new AnonymousClass1(this.this$0, c1388180m7R, this.$onDone, null), 2, null);
                    return Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            }
            Integer version = remotePrivateFlashEntrance.getVersion();
            if (version != null) {
                int iIntValue = version.intValue();
                String schema = remotePrivateFlashEntrance.getSchema();
                if (schema != null) {
                    flashbackSchemaInfo = FlashbackSchemaInfo.Companion.toFlashbackSchemaInfo(schema);
                } else {
                    flashbackSchemaInfo = null;
                }
                String coverUrl = remotePrivateFlashEntrance.getCoverUrl();
                if (flashbackSchemaInfo != null && flashbackSchemaInfo.getHasAweme()) {
                    z = true;
                } else {
                    z = false;
                }
                String str = "";
                if (z) {
                    if (coverUrl != null) {
                        MemoriesEntranceType memoriesEntranceType = MemoriesEntranceType.FLASHBACK;
                        FlashbackEntranceCategory flashbackEntranceCategory = FlashbackEntranceCategory.AWEME_FLASHBACK;
                        String schema2 = remotePrivateFlashEntrance.getSchema();
                        if (schema2 != null) {
                            str = schema2;
                        }
                        c1388180m7R = new C1388180m7R(memoriesEntranceType, coverUrl, flashbackEntranceCategory, str, iIntValue, listPreFilterServerInfo);
                    }
                } else {
                    LocalMemoryInfo localMemoryInfo2 = C0JZ8.LIZ().getLocalMemoryInfo(fragmentActivity);
                    if (localMemoryInfo2 == null) {
                        ILocalMemoryHelper iLocalMemoryHelperLIZ = C0JZ8.LIZ();
                        if (listPreFilterServerInfo == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        } else {
                            listEmptyList = listPreFilterServerInfo;
                        }
                        LocalMemoryInfo themeVideoCover = iLocalMemoryHelperLIZ.getThemeVideoCover(listEmptyList);
                        if (themeVideoCover == null) {
                            MemoriesEntranceType memoriesEntranceType2 = MemoriesEntranceType.FLASHBACK;
                            String coverUrl2 = remotePrivateFlashEntrance.getCoverUrl();
                            if (coverUrl2 == null) {
                                coverUrl2 = "";
                            }
                            FlashbackEntranceCategory flashbackEntranceCategory2 = FlashbackEntranceCategory.DEFAULT;
                            String schema3 = remotePrivateFlashEntrance.getSchema();
                            if (schema3 != null) {
                                str = schema3;
                            }
                            c1388180m7R = new C1388180m7R(memoriesEntranceType2, coverUrl2, flashbackEntranceCategory2, str, iIntValue, listPreFilterServerInfo);
                        } else {
                            c1388180m7R = new C1388180m7R(MemoriesEntranceType.FLASHBACK, themeVideoCover.getCover(), FlashbackEntranceCategory.LOCAL_FLASHBACK, themeVideoCover.getSchema(), iIntValue, listPreFilterServerInfo);
                            c1388180m7R.LJI = true;
                        }
                    } else {
                        c1388180m7R = new C1388180m7R(MemoriesEntranceType.FLASHBACK, localMemoryInfo2.getCover(), FlashbackEntranceCategory.LOCAL_FLASHBACK, localMemoryInfo2.getSchema(), iIntValue, listPreFilterServerInfo);
                    }
                }
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new AnonymousClass1(this.this$0, c1388180m7R, this.$onDone, null), 2, null);
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
