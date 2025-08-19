package com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson;

import X.C404720Fn9;
import X.C842850WvA;
import X.C842870WvC;
import X.C843710WwY;
import X.C843850Wwm;
import X.C843910Wws;
import X.C844080Wx9;
import X.C845470WzO;
import X.C845530WzU;
import X.C847700X7d;
import X.InterfaceC842860WvB;
import X.InterfaceC844280WxT;
import X.InterfaceC845230Wz0;
import X.InterfaceC845410WzI;
import X.InterfaceC845420WzJ;
import X.InterfaceC845440WzL;
import X.InterfaceC845500WzR;
import X.InterfaceC845520WzT;
import android.view.View;
import androidx.lifecycle.ViewModelLazy;
import com.GlobalProxyLancet;
import com.bytedance.classroom.classroom_base.tools.constant.LessonType;
import com.bytedance.ies.ezlist.adapter.EzListAdapter;
import com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder;
import com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.AbsLabelLessonComponentBinder;
import com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.DefaultLessonComponentBinder;
import com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.LiveLessonComponentBinder;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonListSourceType;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonStatus;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonVideoPlayState;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes14.dex */
public final class ClassroomLessonViewHolder extends AbsLessonCellViewHolder<LessonState, InterfaceC845500WzR, InterfaceC845410WzI> {
    public static final C845530WzU Companion = new Object() { // from class: X.0WzU
    };
    public static final HashMap<C404720Fn9, String> clickCellShowBarrier = new HashMap<>();
    public static final HashMap<C404720Fn9, String> unselectCellShowBarrier = new HashMap<>();
    public final LessonState defaultState;
    public final C404720Fn9 env;
    public final Lazy rootViewModel$delegate;

    @Override // com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.AbsLessonCellViewHolder
    public LessonState getDefaultState() {
        return this.defaultState;
    }

    private final C843710WwY getRootViewModel() {
        return (C843710WwY) this.rootViewModel$delegate.getValue();
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.AbsLessonCellViewHolder
    public int layoutId() {
        if (getInHorizontal()) {
            return R.layout.__res_0x7f0d06a6;
        }
        return R.layout.__res_0x7f0d06b1;
    }

    @Override // X.AbstractC845430WzK
    public void onCellShow() {
        LessonState state = getState();
        if (state != null) {
            String uniqueId = state.getUniqueId();
            HashMap<C404720Fn9, String> map = clickCellShowBarrier;
            if (Intrinsics.areEqual(uniqueId, map.get(this.env))) {
                map.put(this.env, null);
                return;
            }
            HashMap<C404720Fn9, String> map2 = unselectCellShowBarrier;
            if (Intrinsics.areEqual(uniqueId, map2.get(this.env))) {
                map2.put(this.env, null);
            } else {
                logCellShowOrClick(false, state);
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.AbsLessonCellViewHolder
    public void onClick(LessonState state) {
        String uniqueId;
        Intrinsics.checkNotNullParameter(state, "state");
        super.onClick((ClassroomLessonViewHolder) state);
        if (state.getPlayState().isSelected()) {
            return;
        }
        boolean z = true;
        logCellShowOrClick(true, state);
        clickCellShowBarrier.put(this.env, state.getUniqueId());
        LessonState currentLesson = getPageViewModel().hl1().getCurrentLesson();
        HashMap<C404720Fn9, String> map = unselectCellShowBarrier;
        C404720Fn9 c404720Fn9 = this.env;
        if (currentLesson != null) {
            uniqueId = currentLesson.getUniqueId();
        } else {
            uniqueId = null;
        }
        map.put(c404720Fn9, uniqueId);
        if (getSourceType() != LessonListSourceType.FILTER_CATEGORY) {
            z = false;
        }
        getPageViewModel().il1(new ALambdaS493S0200000_20(this, state, 11));
        switchLesson(z, state);
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.AbsLessonCellViewHolder
    public void bind(InterfaceC845410WzI interfaceC845410WzI) {
        Intrinsics.checkNotNullParameter(interfaceC845410WzI, "<this>");
        interfaceC845410WzI.LJIILJJIL(new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.ClassroomLessonViewHolder.bind.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((LessonState) obj).getLessonStatus();
            }
        });
        interfaceC845410WzI.LIZ(new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.ClassroomLessonViewHolder.bind.2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((LessonState) obj).getPlayState();
            }
        });
        interfaceC845410WzI.LIZJ(new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.ClassroomLessonViewHolder.bind.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((LessonState) obj).getSequence();
            }
        });
        interfaceC845410WzI.LIZIZ(new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.ClassroomLessonViewHolder.bind.4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((InterfaceC845520WzT) obj).getTitleView();
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.ClassroomLessonViewHolder.bind.5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((LessonState) obj).getTitle();
            }
        });
        interfaceC845410WzI.LJII(new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.ClassroomLessonViewHolder.bind.6
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((InterfaceC845500WzR) obj).LJIIJ();
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.ClassroomLessonViewHolder.bind.7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((LessonState) obj).getPlayState();
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.ClassroomLessonViewHolder.bind.8
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((LessonState) obj).getSequence();
            }
        });
        interfaceC845410WzI.LJIIJ(new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.ClassroomLessonViewHolder.bind.9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((InterfaceC845500WzR) obj).LIZ();
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.ClassroomLessonViewHolder.bind.10
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((LessonState) obj).getPlayState();
            }
        });
        interfaceC845410WzI.LJIILIIL(new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.ClassroomLessonViewHolder.bind.11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((InterfaceC845500WzR) obj).LIZLLL();
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.ClassroomLessonViewHolder.bind.12
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((LessonState) obj).getPlayState();
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.ClassroomLessonViewHolder.bind.13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((LessonState) obj).getLessonStatus();
            }
        });
        interfaceC845410WzI.LJI(new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.ClassroomLessonViewHolder.bind.14
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((InterfaceC845500WzR) obj).LJ();
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.ClassroomLessonViewHolder.bind.15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((LessonState) obj).getPlayState();
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.ClassroomLessonViewHolder.bind.16
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Double.valueOf(((LessonState) obj).getTimeInfo());
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.ClassroomLessonViewHolder.bind.17
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((LessonState) obj).getLessonStatus();
            }
        });
        interfaceC845410WzI.LJIILL(new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.ClassroomLessonViewHolder.bind.18
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((InterfaceC845500WzR) obj).LJII();
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.ClassroomLessonViewHolder.bind.19
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((LessonState) obj).getPlayState();
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.ClassroomLessonViewHolder.bind.20
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((LessonState) obj).getLessonStatus();
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.ClassroomLessonViewHolder.bind.21
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((LessonState) obj).getStudyStatus());
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.ClassroomLessonViewHolder.bind.22
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((LessonState) obj).getVideo();
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.ClassroomLessonViewHolder.bind.23
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((LessonState) obj).getTrial();
            }
        });
        interfaceC845410WzI.LJ(new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.ClassroomLessonViewHolder.bind.24
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((InterfaceC845500WzR) obj).LJIIIZ();
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.ClassroomLessonViewHolder.bind.25
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((LessonState) obj).getLessonStatus();
            }
        });
        interfaceC845410WzI.LJIIIIZZ(new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.ClassroomLessonViewHolder.bind.26
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((InterfaceC845500WzR) obj).getDivider();
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.ClassroomLessonViewHolder.bind.27
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((LessonState) obj).getTrial();
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.ClassroomLessonViewHolder.bind.28
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((LessonState) obj).getLessonStatus();
            }
        });
        if (interfaceC845410WzI instanceof InterfaceC845440WzL) {
            ((InterfaceC845440WzL) interfaceC845410WzI).LIZLLL(new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.ClassroomLessonViewHolder.bind.29
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((InterfaceC845500WzR) obj).LJI();
                }
            }, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.ClassroomLessonViewHolder.bind.30
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((LessonState) obj).getLessonStatus();
                }
            });
        }
        if (interfaceC845410WzI instanceof InterfaceC845420WzJ) {
            InterfaceC845420WzJ interfaceC845420WzJ = (InterfaceC845420WzJ) interfaceC845410WzI;
            interfaceC845420WzJ.LJIIIZ(new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.ClassroomLessonViewHolder.bind.31
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((InterfaceC845500WzR) obj).LJIIIIZZ();
                }
            }, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.ClassroomLessonViewHolder.bind.32
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((LessonState) obj).getPlayState();
                }
            });
            interfaceC845420WzJ.LJIIL(new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.ClassroomLessonViewHolder.bind.33
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((InterfaceC845500WzR) obj).LJIIL();
                }
            }, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.ClassroomLessonViewHolder.bind.34
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((LessonState) obj).getTeacherInfo();
                }
            }, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.ClassroomLessonViewHolder.bind.35
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((LessonState) obj).getPlayState();
                }
            });
        }
    }

    private final void switchLesson(boolean z, LessonState lessonState) {
        C847700X7d c847700X7d;
        EzListAdapter<Object, InterfaceC844280WxT> adapter = getAdapter();
        Object objLLLLLLLLLL = null;
        if ((adapter instanceof C847700X7d) && (c847700X7d = (C847700X7d) adapter) != null) {
            objLLLLLLLLLL = c847700X7d.LLLLLLLLLL(InterfaceC845230Wz0.class);
        }
        InterfaceC845230Wz0 interfaceC845230Wz0 = (InterfaceC845230Wz0) objLLLLLLLLLL;
        if (interfaceC845230Wz0 != null) {
            interfaceC845230Wz0.LJJLIIIJJI(z, lessonState);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.AbsLessonCellViewHolder
    public boolean tryReuseBinder(LessonState lessonState, LessonState newData) {
        Intrinsics.checkNotNullParameter(newData, "newData");
        if (lessonState == null || lessonState.getLessonStatus().getLessonType() != newData.getLessonStatus().getLessonType()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.AbsLessonCellViewHolder
    public InterfaceC845410WzI createBinder(View view, final LessonState data) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(data, "data");
        final C845470WzO c845470WzO = new C845470WzO(view, getInHorizontal(), getInFullScreen(), getInLandscape());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(' ');
        sb.append(getInFullScreen());
        sb.append(' ');
        C844080Wx9.LIZIZ("Classroom_ViewHolder", StringBuilderCache.release(sb));
        if (data.getLessonStatus().getLessonType() == LessonType.AudioLesson && getInFullScreen()) {
            return new AbsLabelLessonComponentBinder(data, c845470WzO) { // from class: X.0WzN
                @Override // com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.DefaultLessonComponentBinder
                public final String LJIIZILJ() {
                    if (this.LIZIZ.LIZJ()) {
                        return "player_anim/classroom_lesson_video_playing_white.json";
                    }
                    return this.LJII;
                }

                @Override // com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.DefaultLessonComponentBinder
                public final int LJIJ() {
                    if (this.LIZIZ.LIZJ()) {
                        return R.drawable.__res_0x7f080fec;
                    }
                    return this.LJFF;
                }

                @Override // com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.DefaultLessonComponentBinder
                public final int LJIJI() {
                    if (this.LIZIZ.LIZJ()) {
                        return R.drawable.__res_0x7f080fee;
                    }
                    return this.LJI;
                }

                @Override // com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.DefaultLessonComponentBinder
                public final int LJIILLIIL() {
                    if (this.LIZIZ.LIZJ()) {
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZIZ.getRootView().getContext(), R.color.__res_0x7f060096);
                    }
                    return this.LIZLLL;
                }

                @Override // com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.lesson.provider.DefaultLessonComponentBinder
                public final int LJIJJ() {
                    if (this.LIZIZ.LIZJ()) {
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZIZ.getRootView().getContext(), R.color.ConstTextInverse);
                    }
                    return this.LJ;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(data, c845470WzO);
                    Intrinsics.checkNotNullParameter(data, "s");
                    Intrinsics.checkNotNullParameter(c845470WzO, "c");
                }
            };
        }
        if (data.getLessonStatus().getLessonType() == LessonType.LiveLesson) {
            return new LiveLessonComponentBinder(data, c845470WzO);
        }
        return new DefaultLessonComponentBinder(data, c845470WzO);
    }

    private final void logCellShowOrClick(boolean z, LessonState lesson) {
        String str;
        String str2;
        String str3;
        if (getInHorizontal()) {
            str = "lesson_menu";
        } else {
            str = "all_lesson";
        }
        HashMap<String, String> commonParams = getRootViewModel().Zk1();
        Intrinsics.checkNotNullParameter(lesson, "lesson");
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        C842870WvC c842870WvC = new C842870WvC();
        c842870WvC.LJ(commonParams);
        if (z) {
            str2 = "click";
        } else {
            str2 = "show";
        }
        InterfaceC842860WvB.LIZ.getClass();
        c842870WvC.LIZLLL("event_type", str2, C842850WvA.LIZIZ);
        InterfaceC842860WvB.LIZ.getClass();
        c842870WvC.LIZLLL("position", str, C842850WvA.LIZIZ);
        c842870WvC.LIZ(lesson.getStudyStatus(), "progress");
        String uniqueId = lesson.getUniqueId();
        InterfaceC842860WvB.LIZ.getClass();
        c842870WvC.LIZLLL("card_lesson_id", uniqueId, C842850WvA.LIZIZ);
        String title = lesson.getTitle();
        InterfaceC842860WvB.LIZ.getClass();
        c842870WvC.LIZLLL("card_lesson_name", title, C842850WvA.LIZIZ);
        int i = C843910Wws.LIZ[lesson.getLessonStatus().getLessonType().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    str3 = UGCMonitor.TYPE_VIDEO;
                }
                C843850Wwm.LIZ("ep_course_lesson_card", c842870WvC.LIZ);
            }
            str3 = "audio";
        } else {
            str3 = "live";
        }
        InterfaceC842860WvB.LIZ.getClass();
        c842870WvC.LIZLLL("switch_lesson_type", str3, C842850WvA.LIZIZ);
        C843850Wwm.LIZ("ep_course_lesson_card", c842870WvC.LIZ);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Fn9] */
    public ClassroomLessonViewHolder(int i, final boolean z, final boolean z2, final boolean z3) {
        super(i, z, z2, z3);
        this.env = new Object(z, z2, z3) { // from class: X.0Fn9
            public final boolean LIZ;
            public final boolean LIZIZ;
            public final boolean LIZJ;

            public final Object[] LIZ() {
                return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof C404720Fn9) {
                    return CheckNpe.checkEqual(((C404720Fn9) obj).LIZ(), LIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("ClassroomLessonViewHolder$ClickEnvRecord:%s,%s,%s", LIZ());
            }

            {
                this.LIZ = z;
                this.LIZIZ = z2;
                this.LIZJ = z3;
            }
        };
        this.defaultState = new LessonState("", "", "", 0.0d, 0, 0, LessonVideoPlayState.NOT_PLAYED, null, null, null, null, LessonStatus.VIDEO, null, null, null, "", null);
        AFLambdaS318S0000000_20 aFLambdaS318S0000000_20 = AFLambdaS318S0000000_20.get$arr$(83);
        this.rootViewModel$delegate = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C843710WwY.class), new ALambdaS851S0100000_20(this, (EzViewHolder<?>) 201), aFLambdaS318S0000000_20, 0);
    }
}
