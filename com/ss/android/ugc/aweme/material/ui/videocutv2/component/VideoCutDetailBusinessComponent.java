package com.ss.android.ugc.aweme.material.ui.videocutv2.component;

import X.AbstractC1224890hs4;
import X.C05CR;
import X.C0FVY;
import X.C1325190kTq;
import X.C1325230kTu;
import X.C1325280kTz;
import X.C1325320kU3;
import X.C1355705Ce;
import X.C544300LGf;
import X.C897603Vz;
import Y.AObserverS258S0100000_28;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import com.bytedance.android.ug.VideoCutDiversionTraceUtil;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.param.FollowShotDetailParam;
import com.ss.android.ugc.aweme.detailpage.arch.container.BaseDetailPageActivity;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.material.VideoCutDetailUtils;
import com.ss.android.ugc.aweme.material.ui.videocut.VideoCutDetailPageViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes22.dex */
public final class VideoCutDetailBusinessComponent extends AbstractC1224890hs4 {
    public final VideoCutDetailPageViewModel d;
    public C1325280kTz e;
    public final C1355705Ce f;
    public boolean g;
    public final Lazy h;
    public int i;

    @Override // X.AbstractC1224890hs4, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) throws JSONException {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1224890hs4
    public final C1325230kTu LJIIJ() {
        return new C1325230kTu();
    }

    @Override // X.AbstractC1224890hs4
    public final void onStop() {
        super.onStop();
        this.i = -1;
    }

    @Override // X.AbstractC1224890hs4
    public final VideoCutDetailRootModule LJIIJJI() {
        return new VideoCutDetailRootModule(new ALambdaS859S0100000_28(this, 412));
    }

    @Override // X.AbstractC1224890hs4
    public final void onPause() {
        String str;
        String str2;
        String str3 = VideoCutDiversionTraceUtil.LIZIZ;
        C1325280kTz c1325280kTz = this.e;
        String string = null;
        if (c1325280kTz != null) {
            str = c1325280kTz.LIZIZ;
            str2 = c1325280kTz.LJII;
            string = Long.valueOf(c1325280kTz.LIZ).toString();
        } else {
            str = null;
            str2 = null;
        }
        VideoCutDiversionTraceUtil.endRecodeOnExitMiddlePage(str3, "", str, str2, string);
    }

    @Override // X.AbstractC1224890hs4
    public final void onResume() {
        String str;
        super.onResume();
        C1325280kTz c1325280kTz = this.e;
        String str2 = null;
        if (c1325280kTz != null) {
            str = c1325280kTz.LJFF;
            str2 = c1325280kTz.LJI;
        } else {
            str = null;
        }
        VideoCutDiversionTraceUtil.beginRecordOnEnterMiddlePage(str, str2);
    }

    public final void LJIIL() {
        long j;
        LIZJ();
        VideoCutDetailPageViewModel videoCutDetailPageViewModel = this.d;
        C1325280kTz c1325280kTz = this.e;
        if (c1325280kTz != null) {
            j = c1325280kTz.LIZ;
        } else {
            j = -1;
        }
        videoCutDetailPageViewModel.bl1(CollectionsKt__CollectionsJVMKt.listOf(new C897603Vz(j, 1)));
        this.d.al1();
        C1325280kTz c1325280kTz2 = this.e;
        if (c1325280kTz2 != null) {
            LIZ(LIZIZ(), c1325280kTz2);
            this.f.Yk1(1);
        } else {
            this.f.Yk1(2);
        }
    }

    @Override // X.AbstractC1224890hs4
    public final void LIZLLL() {
        C1325280kTz c1325280kTz = this.e;
        if (c1325280kTz != null && c1325280kTz.LIZ != -1) {
            LJIIL();
            this.d.c.observe(this.a, new C0FVY(new Function1<C1325190kTq, Unit>() { // from class: com.ss.android.ugc.aweme.material.ui.videocutv2.component.VideoCutDetailBusinessComponent$initData$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C1325190kTq c1325190kTq) {
                    String str;
                    int i;
                    String uid;
                    String str2;
                    String strValueOf;
                    Long lValueOf;
                    C1325190kTq c1325190kTq2 = c1325190kTq;
                    if (c1325190kTq2 != null) {
                        VideoCutDetailBusinessComponent videoCutDetailBusinessComponent = this.this$0;
                        videoCutDetailBusinessComponent.getClass();
                        videoCutDetailBusinessComponent.LIZ(videoCutDetailBusinessComponent.LIZIZ(), c1325190kTq2);
                        VideoCutDetailBusinessComponent videoCutDetailBusinessComponent2 = this.this$0;
                        if (!videoCutDetailBusinessComponent2.g) {
                            if (videoCutDetailBusinessComponent2.i == -1) {
                                Lazy lazy = VideoCutDetailUtils.LIZIZ;
                                videoCutDetailBusinessComponent2.i = VideoCutDetailUtils.LJIIIZ(videoCutDetailBusinessComponent2.a) ? 1 : 0;
                            }
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            C1325280kTz c1325280kTz2 = this.this$0.e;
                            String str3 = null;
                            if (c1325280kTz2 != null) {
                                str = c1325280kTz2.LIZIZ;
                            } else {
                                str = null;
                            }
                            eventMapBuilderNewBuilder.appendParam("group_id", str);
                            eventMapBuilderNewBuilder.appendParam("app_name", "lv");
                            eventMapBuilderNewBuilder.appendParam("is_install_lv", this.this$0.i);
                            if (c1325190kTq2.LJIIJ() == 1) {
                                i = 0;
                            } else {
                                i = 1;
                            }
                            eventMapBuilderNewBuilder.appendParam("video_type_id", i);
                            eventMapBuilderNewBuilder.appendParam("template_id", c1325190kTq2.LJIIIZ());
                            User userLIZ = c1325190kTq2.LIZ();
                            if (userLIZ != null) {
                                uid = userLIZ.getUid();
                            } else {
                                uid = null;
                            }
                            eventMapBuilderNewBuilder.appendParam("author_id", uid);
                            FragmentActivity fragmentActivity = this.this$0.a;
                            if (fragmentActivity != null) {
                                C1325320kU3.LIZIZ(C1325320kU3.LIZLLL(fragmentActivity), eventMapBuilderNewBuilder);
                            }
                            C1325280kTz c1325280kTz3 = this.this$0.e;
                            if (c1325280kTz3 != null) {
                                str2 = c1325280kTz3.LJIIJ;
                            } else {
                                str2 = null;
                            }
                            C1325320kU3.LIZ(str2, eventMapBuilderNewBuilder);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_transfer_home_page", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.material.ui.videocutv2.component.VideoCutDetailBusinessComponent", "com.ss.android.ugc.aweme.material.ui.videocutv2.component.VideoCutDetailBusinessComponent$initData$1", "invoke", "(Lcom/ss/android/ugc/aweme/material/TemplateResponseItem;)V", "0");
                            Long lValueOf2 = Long.valueOf(this.this$0.a.getIntent().getLongExtra("music_id", 0L));
                            if (lValueOf2.longValue() <= 0 || (strValueOf = String.valueOf(lValueOf2.longValue())) == null) {
                                strValueOf = "";
                            }
                            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder2.appendParam("mv_type", "jianying");
                            eventMapBuilderNewBuilder2.appendParam("music_id", strValueOf);
                            C1325280kTz c1325280kTz4 = this.this$0.e;
                            if (c1325280kTz4 != null) {
                                lValueOf = Long.valueOf(c1325280kTz4.LIZ);
                            } else {
                                lValueOf = null;
                            }
                            eventMapBuilderNewBuilder2.appendParam("mv_id", lValueOf);
                            C1325280kTz c1325280kTz5 = this.this$0.e;
                            if (c1325280kTz5 != null) {
                                str3 = c1325280kTz5.LJ;
                            }
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            C544300LGf.LIZIZ(str3, linkedHashMap);
                            for (Map.Entry entry : linkedHashMap.entrySet()) {
                                String str4 = (String) entry.getKey();
                                Object value = entry.getValue();
                                if (value != null) {
                                    if (value instanceof String) {
                                        eventMapBuilderNewBuilder2.appendParam(str4, (String) value);
                                    } else {
                                        eventMapBuilderNewBuilder2.appendParam(str4, value);
                                    }
                                }
                            }
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_mv_detail", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.material.ui.videocutv2.component.VideoCutDetailBusinessComponent", "com.ss.android.ugc.aweme.material.ui.videocutv2.component.VideoCutDetailBusinessComponent$initData$1", "invoke", "(Lcom/ss/android/ugc/aweme/material/TemplateResponseItem;)V", "0");
                            this.this$0.g = true;
                        }
                        this.this$0.f.Yk1(1);
                    } else {
                        this.this$0.f.Yk1(2);
                    }
                    return Unit.INSTANCE;
                }
            }));
            this.d.e.observe(this.a, new C0FVY(new ALambdaS912S0100000_28(this, 211)));
            ((C05CR) this.h.getValue()).c.observe(this.a, new AObserverS258S0100000_28(this, 19));
        }
    }

    @Override // X.AbstractC1224890hs4
    public final void onCreate() {
        String str;
        Long lValueOf;
        super.onCreate();
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        C1325280kTz c1325280kTz = this.e;
        String str2 = null;
        if (c1325280kTz != null) {
            str = c1325280kTz.LIZLLL;
        } else {
            str = null;
        }
        eventMapBuilder.appendParam("enter_from", str);
        Lazy lazy = VideoCutDetailUtils.LIZIZ;
        eventMapBuilder.appendParam("is_install", VideoCutDetailUtils.LJIIIZ(this.a) ? 1 : 0);
        C1325280kTz c1325280kTz2 = this.e;
        if (c1325280kTz2 != null) {
            lValueOf = Long.valueOf(c1325280kTz2.LIZ);
        } else {
            lValueOf = null;
        }
        eventMapBuilder.appendParam("template_id", lValueOf);
        C1325280kTz c1325280kTz3 = this.e;
        if (c1325280kTz3 != null) {
            str2 = c1325280kTz3.LIZIZ;
        }
        eventMapBuilder.appendParam("group_id", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_lv_detail", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.material.ui.videocutv2.component.VideoCutDetailBusinessComponent", "com.ss.android.ugc.aweme.material.ui.videocutv2.component.VideoCutDetailBusinessComponent", "onCreate", "()V", "0");
    }

    @Override // X.AbstractC1224890hs4
    public final void LIZJ() {
        FollowShotDetailParam followShotDetailParam;
        long longExtra = this.a.getIntent().getLongExtra("template_id", -1L);
        String stringExtra = this.a.getIntent().getStringExtra("aweme_item_id");
        String str = "";
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = this.a.getIntent().getStringExtra("topic_id");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        String stringExtra3 = this.a.getIntent().getStringExtra("enter_from");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        String stringExtra4 = this.a.getIntent().getStringExtra("activity_mob_json");
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        String stringExtra5 = this.a.getIntent().getStringExtra("diversion_enter_from");
        if (stringExtra5 == null && (stringExtra5 = this.a.getIntent().getStringExtra("enter_from")) == null) {
            stringExtra5 = "";
        }
        String stringExtra6 = this.a.getIntent().getStringExtra("from_entrance");
        if (stringExtra6 == null && (stringExtra6 = this.a.getIntent().getStringExtra("enter_from")) == null) {
            stringExtra6 = "";
        }
        String stringExtra7 = this.a.getIntent().getStringExtra("author_id");
        if (stringExtra7 == null) {
            stringExtra7 = "";
        }
        String stringExtra8 = this.a.getIntent().getStringExtra("download_url");
        if (stringExtra8 != null) {
            str = stringExtra8;
        }
        String stringExtra9 = this.a.getIntent().getStringExtra("server_jump_lv_schema");
        String stringExtra10 = this.a.getIntent().getStringExtra("lv_log_extra");
        Serializable serializableExtra = this.a.getIntent().getSerializableExtra("follow_shot_detail_param");
        if (serializableExtra instanceof FollowShotDetailParam) {
            followShotDetailParam = (FollowShotDetailParam) serializableExtra;
        } else {
            followShotDetailParam = null;
        }
        this.e = new C1325280kTz(longExtra, stringExtra, stringExtra2, stringExtra3, stringExtra4, stringExtra5, stringExtra6, stringExtra7, str, stringExtra9, stringExtra10, followShotDetailParam, this.a.getIntent().getStringExtra("outer_anchor_info_log_extra"));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoCutDetailBusinessComponent(BaseDetailPageActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        ViewModelStoreOwner viewModelStoreOwner = this.a;
        Intrinsics.checkNotNull(viewModelStoreOwner, "null cannot be cast to non-null type com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner");
        this.d = (VideoCutDetailPageViewModel) new ViewModelProvider(viewModelStoreOwner, ((QViewModelOwner) viewModelStoreOwner).getFactory()).get(VideoCutDetailPageViewModel.class);
        ViewModelStoreOwner viewModelStoreOwner2 = this.a;
        Intrinsics.checkNotNull(viewModelStoreOwner2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner");
        this.f = (C1355705Ce) new ViewModelProvider(viewModelStoreOwner2, ((QViewModelOwner) viewModelStoreOwner2).getFactory()).get(C1355705Ce.class);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 426));
        this.i = -1;
    }
}
