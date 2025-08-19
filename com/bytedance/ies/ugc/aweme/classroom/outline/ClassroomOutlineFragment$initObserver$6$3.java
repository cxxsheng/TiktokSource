package com.bytedance.ies.ugc.aweme.classroom.outline;

import X.C780490Ucm;
import X.C780520Ucp;
import X.C842370WuO;
import X.C844080Wx9;
import X.C844330WxY;
import X.C844420Wxh;
import X.C844440Wxj;
import X.C844500Wxp;
import X.InterfaceC780500Ucn;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.ugc.aweme.classroom.bean.Course;
import com.bytedance.ies.ugc.aweme.classroom.bean.CourseResponse;
import com.bytedance.ies.ugc.aweme.classroom.bean.ServiceEntrance;
import com.bytedance.ies.ugc.aweme.classroom.datasource.ClassroomCourseInfoViewModel;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ClassroomLessonOperationViewModel;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.VideoHeightType;
import com.bytedance.ies.ugc.aweme.classroom.model.ClassroomEnterParams;
import com.bytedance.ies.ugc.aweme.classroom.vm.ClassroomPageState;
import com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseStateViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.outline.ClassroomOutlineFragment$initObserver$6$3", f = "ClassroomOutlineFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class ClassroomOutlineFragment$initObserver$6$3 extends SuspendLambda implements Function2<C844440Wxj, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ClassroomOutlineFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassroomOutlineFragment$initObserver$6$3(ClassroomOutlineFragment classroomOutlineFragment, Continuation<? super ClassroomOutlineFragment$initObserver$6$3> continuation) {
        super(2, continuation);
        this.this$0 = classroomOutlineFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ClassroomOutlineFragment$initObserver$6$3 classroomOutlineFragment$initObserver$6$3 = new ClassroomOutlineFragment$initObserver$6$3(this.this$0, continuation);
        classroomOutlineFragment$initObserver$6$3.L$0 = obj;
        return classroomOutlineFragment$initObserver$6$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C844440Wxj c844440Wxj, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c844440Wxj, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C780490Ucm c780490Ucm;
        boolean zCanScrollVertically;
        boolean zAreEqual;
        RecyclerView recyclerView;
        int iNextIndex;
        List<ServiceEntrance> serviceEntranceList;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C844440Wxj c844440Wxj = (C844440Wxj) this.L$0;
            final ClassroomOutlineFragment classroomOutlineFragment = this.this$0;
            classroomOutlineFragment.getClass();
            int i = C844420Wxh.LIZ[c844440Wxj.LIZ.ordinal()];
            if (i != 1) {
                String action = null;
                if (i != 2) {
                    if (i == 3) {
                        if (c844440Wxj.LIZIZ instanceof C844500Wxp) {
                            Iterator<T> it = classroomOutlineFragment.wV().getData().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                Object next = it.next();
                                if (next instanceof C842370WuO) {
                                    if (next == null) {
                                        break;
                                    }
                                }
                            }
                            Iterator<InterfaceC780500Ucn> it2 = classroomOutlineFragment.wV().getData().iterator();
                            int i2 = 0;
                            while (true) {
                                if (it2.hasNext()) {
                                    if (it2.next() instanceof C780490Ucm) {
                                        break;
                                    }
                                    i2++;
                                } else {
                                    i2 = -1;
                                    break;
                                }
                            }
                            ArrayList arrayList = new ArrayList();
                            ClassroomPageState classroomPageState = (ClassroomPageState) ((BaseStateViewModel) classroomOutlineFragment.n.getValue()).hl1();
                            Course course = classroomPageState.getCourse();
                            if (course != null) {
                                arrayList.add(new C842370WuO(course));
                            }
                            CourseResponse value = ((ClassroomCourseInfoViewModel) classroomOutlineFragment.h.getValue()).b.getValue();
                            if (value != null && (serviceEntranceList = value.getServiceEntranceList()) != null && Intrinsics.areEqual(classroomPageState.isTrialMode(), Boolean.TRUE) && (!serviceEntranceList.isEmpty())) {
                                arrayList.add(new C844330WxY(serviceEntranceList));
                            }
                            RecyclerView recyclerView2 = classroomOutlineFragment.getRecyclerView();
                            if (recyclerView2 != null) {
                                zCanScrollVertically = recyclerView2.canScrollVertically(-1);
                            } else {
                                zCanScrollVertically = false;
                            }
                            if (i2 > -1) {
                                IntRange intRangeUntil = RangesKt___RangesKt.until(i2, i2 + 1);
                                classroomOutlineFragment.wV().LJ(CollectionsKt__CollectionsKt.emptyList(), intRangeUntil);
                                classroomOutlineFragment.vV(intRangeUntil.getFirst(), arrayList, false);
                            } else {
                                classroomOutlineFragment.vV(0, arrayList, true);
                            }
                            Course course2 = classroomPageState.getCourse();
                            if (course2 != null) {
                                if (course2.getLessonNum() != null && course2.getLessonNum().longValue() > 0) {
                                    Iterator<InterfaceC780500Ucn> it3 = classroomOutlineFragment.wV().getData().iterator();
                                    int i3 = 0;
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            break;
                                        }
                                        if (it3.next() instanceof C780520Ucp) {
                                            int i4 = i3 - 1;
                                            if (i4 > -1) {
                                                C844080Wx9.LIZ("ClassroomLowMemory", "reInsert lesson list view holder!");
                                                classroomOutlineFragment.uV(i4 + 1, new InterfaceC780500Ucn() { // from class: X.0Wxd
                                                }, true);
                                            }
                                        } else {
                                            i3++;
                                        }
                                    }
                                }
                                ClassroomEnterParams classroomEnterParams = classroomOutlineFragment.getRootViewModel().a;
                                if (classroomEnterParams != null) {
                                    action = classroomEnterParams.getAction();
                                }
                                if (Intrinsics.areEqual(action, ClassroomEnterParams.ClassroomEnterAction.OPEN_LESSON_PAGE.getValue()) && classroomOutlineFragment.getActivity() != null) {
                                    ((ClassroomLessonOperationViewModel) classroomOutlineFragment.e.getValue()).ll1(OrientationType.HALF_SCREEN);
                                    ClassroomLessonOperationViewModel.gl1((ClassroomLessonOperationViewModel) classroomOutlineFragment.e.getValue(), VideoHeightType.MIN_HEIGHT);
                                }
                            }
                            boolean zAreEqual2 = Intrinsics.areEqual(((ClassroomPageState) ((BaseStateViewModel) classroomOutlineFragment.n.getValue()).hl1()).isTrialMode(), Boolean.TRUE);
                            boolean zIsNotNullOrEmpty = LoaderUtil.INSTANCE.isNotNullOrEmpty(((ClassroomCourseInfoViewModel) classroomOutlineFragment.h.getValue()).d.getValue());
                            ClassroomEnterParams classroomEnterParams2 = classroomOutlineFragment.getRootViewModel().a;
                            if (classroomEnterParams2 != null) {
                                zAreEqual = Intrinsics.areEqual(classroomEnterParams2.getEnterFromClass(), Boolean.FALSE);
                            } else {
                                zAreEqual = false;
                            }
                            if (zAreEqual2 && zIsNotNullOrEmpty && zAreEqual) {
                                List<InterfaceC780500Ucn> data = classroomOutlineFragment.wV().getData();
                                ListIterator<InterfaceC780500Ucn> listIterator = data.listIterator(data.size());
                                while (true) {
                                    if (listIterator.hasPrevious()) {
                                        if (listIterator.previous() instanceof C780520Ucp) {
                                            iNextIndex = listIterator.nextIndex();
                                            break;
                                        }
                                    } else {
                                        iNextIndex = -1;
                                        break;
                                    }
                                }
                                Integer numValueOf = Integer.valueOf(iNextIndex);
                                if (numValueOf.intValue() > -1) {
                                    classroomOutlineFragment.uV(numValueOf.intValue() + 1, new InterfaceC780500Ucn() { // from class: X.0Wxc
                                    }, true);
                                }
                            }
                            if (!zCanScrollVertically && (recyclerView = classroomOutlineFragment.getRecyclerView()) != null) {
                                TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0Wxb
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        LinearLayoutManager linearLayoutManager;
                                        RecyclerView recyclerView3 = classroomOutlineFragment.getRecyclerView();
                                        RecyclerView.LayoutManager layoutManager = null;
                                        if (recyclerView3 != null) {
                                            layoutManager = recyclerView3.getLayoutManager();
                                        }
                                        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                                            linearLayoutManager.scrollToPositionWithOffset(0, 0);
                                        }
                                    }
                                });
                            }
                        }
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    Iterator<InterfaceC780500Ucn> it4 = classroomOutlineFragment.wV().getData().iterator();
                    int i5 = 0;
                    while (true) {
                        if (!it4.hasNext()) {
                            break;
                        }
                        if (it4.next() instanceof C780490Ucm) {
                            if (i5 > -1) {
                                InterfaceC780500Ucn interfaceC780500Ucn = classroomOutlineFragment.wV().get(i5);
                                if (!(interfaceC780500Ucn instanceof C780490Ucm) || (c780490Ucm = (C780490Ucm) interfaceC780500Ucn) == null || !c780490Ucm.LIZ) {
                                    classroomOutlineFragment.wV().LIZLLL(i5, new C780490Ucm(true));
                                }
                            }
                        } else {
                            i5++;
                        }
                    }
                }
            } else {
                Iterator<InterfaceC780500Ucn> it5 = classroomOutlineFragment.wV().getData().iterator();
                int i6 = 0;
                while (true) {
                    if (!it5.hasNext()) {
                        break;
                    }
                    if (it5.next() instanceof C780490Ucm) {
                        if (i6 > -1) {
                            classroomOutlineFragment.wV().LIZLLL(i6, new C780490Ucm(false));
                        }
                    } else {
                        i6++;
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
