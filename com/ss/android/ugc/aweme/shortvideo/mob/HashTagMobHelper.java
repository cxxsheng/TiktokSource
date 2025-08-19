package com.ss.android.ugc.aweme.shortvideo.mob;

import X.AbstractC770040U2l;
import X.C0U4F;
import X.C2317371Fga;
import X.C765500Tth;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.LogPbBean;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.model.RecommendWordMob;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS143S1100000_18;
import kotlin.jvm.internal.ALambdaS30S0500000_18;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS56S1300000_28;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.ALambdaS9S1500000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class HashTagMobHelper extends ViewModel {
    public static final /* synthetic */ int j = 0;
    public String a;
    public LogPbBean b;
    public RecommendWordMob c;
    public String d;
    public AbstractC770040U2l e;
    public List<? extends C0U4F> f;
    public String g;
    public boolean h;
    public String i;

    public final void dl1() {
        CreativeMonitorExperiment.LJII("show_tag", new ALambdaS902S0100000_18(this, 137));
    }

    public final void fl1() {
        if (this.d == null) {
            return;
        }
        List<? extends C0U4F> list = this.f;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            C0U4F c0u4f = list.get(i);
            if (Intrinsics.areEqual(this.d, c0u4f.LIZ.challengeName)) {
                bl1("input_sharp", c0u4f, Integer.valueOf(i), "input", null, null);
                return;
            }
        }
    }

    public final void il1(Integer num) {
        if (num != null) {
            num.intValue();
            CreativeMonitorExperiment.LJII("trending_show", new ALambdaS501S0200000_28(num, this, 69));
        }
    }

    public static String al1(C0U4F c0u4f) {
        Intrinsics.checkNotNullParameter(c0u4f, "<this>");
        if (c0u4f.LJIIIIZZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C765500Tth.LIZIZ().getResources().getString(R.string.__res_0x7f113897));
            sb.append(c0u4f.LIZ.challengeName);
            return StringBuilderCache.release(sb);
        }
        return c0u4f.LIZ.challengeName;
    }

    public final void gl1(String str) {
        if (Intrinsics.areEqual(str, "click_tag_button")) {
            this.h = true;
        } else if (this.h) {
            this.h = false;
            return;
        }
        AbstractC770040U2l abstractC770040U2l = this.e;
        if (abstractC770040U2l != null) {
            abstractC770040U2l.Yk1();
        }
        this.i = str;
        CreativeMonitorExperiment.LJII("show_tag", new ALambdaS143S1100000_18(this, str, 20));
    }

    public final void jl1(C0U4F c0u4f, Integer num) {
        if (c0u4f != null && num != null) {
            num.intValue();
            CreativeMonitorExperiment.LJII("trending_words_click", new ALambdaS56S1300000_28(this, c0u4f, num, c0u4f.LIZ.groupId, 2));
        }
    }

    public final void kl1(C0U4F c0u4f, Integer num) {
        if (num != null) {
            num.intValue();
            CreativeMonitorExperiment.LJII("trending_words_show", new ALambdaS56S1300000_28(this, c0u4f, num, c0u4f.LIZ.groupId, 3));
        }
    }

    public final void Zk1(EventMapBuilder eventMapBuilder, C0U4F c0u4f) {
        if (ABManager.getInstance().getIntValue(true, "enable_challenge_sug_tag", 31744, 0) == 1 && c0u4f != null) {
            if ((c0u4f.LIZLLL & 4) > 0 && !c0u4f.LIZ.isNew(this.d)) {
                eventMapBuilder.appendParam("is_hist", ProfileManager.VERSION);
            } else {
                eventMapBuilder.appendParam("is_hist", "0");
            }
        }
    }

    public static void Yk1(EventMapBuilder eventMapBuilder, EditReportModel editReportModel, Integer num) {
        if (num != null && num.intValue() == 1) {
            eventMapBuilder.appendParam("enter_from", "video_post_page");
        }
        if (editReportModel != null) {
            eventMapBuilder.appendParam("shoot_way", editReportModel.getShootWay());
            eventMapBuilder.appendParam("content_type", editReportModel.getContentType());
            eventMapBuilder.appendParam("content_source", editReportModel.getContentSource());
        }
    }

    public final void cl1(final C0U4F c0u4f, final Integer num, final EditReportModel editReportModel, final Integer num2) {
        final String str = "auto";
        if (c0u4f != null && num != null) {
            num.intValue();
            final String cid = c0u4f.LIZ.getCid();
            CreativeMonitorExperiment.LJII("add_tag", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.mob.HashTagMobHelper$mobHorizontalAddTag$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    String str2;
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam("enter_method", str);
                    String str3 = cid;
                    String json = "";
                    if (str3 == null) {
                        str3 = "";
                    }
                    creativeMobEvent.appendParam("tag_id", str3);
                    creativeMobEvent.appendParam("tag_source", c0u4f.LJII);
                    creativeMobEvent.appendParam("tag_content", c0u4f.LIZ.challengeName);
                    creativeMobEvent.appendParam("inspiration_id", c0u4f.LIZ.inspireId);
                    creativeMobEvent.appendParam("rank", num.toString());
                    creativeMobEvent.appendParam("creation_id", this.a);
                    AbstractC770040U2l abstractC770040U2l = this.e;
                    if (abstractC770040U2l != null) {
                        str2 = abstractC770040U2l.b;
                    } else {
                        str2 = null;
                    }
                    creativeMobEvent.appendParam(MiPushMessage.KEY_TITLE, str2);
                    String str4 = this.g;
                    if (str4 == null) {
                        str4 = "";
                    }
                    creativeMobEvent.appendParam("content_understanding_key", str4);
                    LogPbBean logPbBean = this.b;
                    if (logPbBean != null) {
                        json = GsonProtectorUtils.toJson(C2317371Fga.LIZIZ, logPbBean);
                    }
                    creativeMobEvent.appendParam("log_pb", json);
                    HashTagMobHelper hashTagMobHelper = this;
                    EditReportModel editReportModel2 = editReportModel;
                    Integer num3 = num2;
                    hashTagMobHelper.getClass();
                    HashTagMobHelper.Yk1(creativeMobEvent, editReportModel2, num3);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public final void el1(C0U4F c0u4f, Integer num, EditReportModel editReportModel, Integer num2) {
        if (num != null) {
            num.intValue();
            CreativeMonitorExperiment.LJII("show_tag_words", new ALambdaS9S1500000_18("auto", c0u4f, num, this, editReportModel, num2, 1));
        }
    }

    public final void hl1(C0U4F c0u4f, Integer num, EditReportModel editReportModel, Integer num2) {
        if (num != null) {
            num.intValue();
            CreativeMonitorExperiment.LJII("show_tag_words", new ALambdaS30S0500000_18(this, c0u4f, num, editReportModel, num2, 0));
        }
    }

    public final void bl1(final String str, final C0U4F c0u4f, final Integer num, final String str2, final EditReportModel editReportModel, final Integer num2) {
        if (c0u4f != null && num != null) {
            num.intValue();
            final String cid = c0u4f.LIZ.getCid();
            CreativeMonitorExperiment.LJII("add_tag", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.mob.HashTagMobHelper$mobAddTag$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    String str3;
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam("enter_method", str);
                    String str4 = cid;
                    String json = "";
                    if (str4 == null) {
                        str4 = "";
                    }
                    creativeMobEvent.appendParam("tag_id", str4);
                    String str5 = str2;
                    if (str5 == null) {
                        str5 = c0u4f.LJII;
                    }
                    creativeMobEvent.appendParam("tag_source", str5);
                    creativeMobEvent.appendParam("tag_content", c0u4f.LIZ.challengeName);
                    creativeMobEvent.appendParam("rank", num.toString());
                    creativeMobEvent.appendParam("creation_id", this.a);
                    AbstractC770040U2l abstractC770040U2l = this.e;
                    if (abstractC770040U2l != null) {
                        str3 = abstractC770040U2l.c;
                    } else {
                        str3 = null;
                    }
                    creativeMobEvent.appendParam(MiPushMessage.KEY_TITLE, str3);
                    String str6 = this.g;
                    if (str6 == null) {
                        str6 = "";
                    }
                    creativeMobEvent.appendParam("content_understanding_key", str6);
                    LogPbBean logPbBean = this.b;
                    if (logPbBean != null) {
                        json = GsonProtectorUtils.toJson(C2317371Fga.LIZIZ, logPbBean);
                    }
                    creativeMobEvent.appendParam("log_pb", json);
                    HashTagMobHelper hashTagMobHelper = this;
                    EditReportModel editReportModel2 = editReportModel;
                    Integer num3 = num2;
                    hashTagMobHelper.getClass();
                    HashTagMobHelper.Yk1(creativeMobEvent, editReportModel2, num3);
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
