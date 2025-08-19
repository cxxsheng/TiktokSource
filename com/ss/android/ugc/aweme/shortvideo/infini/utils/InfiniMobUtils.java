package com.ss.android.ugc.aweme.shortvideo.infini.utils;

import X.C500380Jd3;
import X.C711530Roq;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniMobUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static final class Companion {

        public static final class EventBuilder {
            public final CreationData LIZ;
            public final Map<String, String> LIZIZ;

            public final void LIZ() {
                ((HashMap) this.LIZIZ).put("content_source", CreationReviewerExtKt.LJJIJLIJ(this.LIZ));
            }

            public final void LIZIZ() {
                ((HashMap) this.LIZIZ).put("content_type", CreationReviewerExtKt.LJJIL(this.LIZ));
            }

            public final void LIZJ() {
                Map<String, String> map = this.LIZIZ;
                String creationId = this.LIZ.getEditContextModel().getCreationId();
                if (creationId == null) {
                    creationId = C500380Jd3.LIZ();
                }
                ((HashMap) map).put("creation_id", creationId);
            }

            public final void LJ() {
                String str;
                Map<String, String> map = this.LIZIZ;
                if (this.LIZ.getEditorData().getPackData().size() > 1) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                ((HashMap) map).put("is_multi_content", str);
            }

            public final void LJIIIIZZ() {
                C711530Roq mediaCount = this.LIZ.getEditorData().getMediaCount();
                ((HashMap) this.LIZIZ).put("pic_cnt", String.valueOf(mediaCount.LIZIZ));
                ((HashMap) this.LIZIZ).put("video_cnt", String.valueOf(mediaCount.LIZ));
                Map<String, String> map = this.LIZIZ;
                List<InfiniPackData> packData = this.LIZ.getEditorData().getPackData();
                int i = 0;
                if (!(packData instanceof Collection) || !packData.isEmpty()) {
                    Iterator<T> it = packData.iterator();
                    while (it.hasNext()) {
                        if (InfiniPackDataReviewerExtKt.LJJJJLL((InfiniPackData) it.next()) && (i = i + 1) < 0) {
                            CollectionsKt__CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                ((HashMap) map).put("live_cnt", String.valueOf(i));
            }

            public final void LJFF(String event) {
                Intrinsics.checkNotNullParameter(event, "event");
                CreativeMonitorExperiment.LJII(event, new ALambdaS902S0100000_18(this, 136));
            }

            public EventBuilder(CreationData creationData) {
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                this.LIZ = creationData;
                this.LIZIZ = new HashMap();
            }

            public static void LIZLLL(EventBuilder eventBuilder) {
                String from = eventBuilder.LIZ.getEditReportModel().getEnterFrom();
                Intrinsics.checkNotNullParameter(from, "from");
                ((HashMap) eventBuilder.LIZIZ).put("enter_from", from);
            }

            public static void LJIIIZ(EventBuilder eventBuilder) {
                String shootWay = eventBuilder.LIZ.getEditReportModel().getShootWay();
                if (shootWay == null) {
                    shootWay = "";
                }
                ((HashMap) eventBuilder.LIZIZ).put("shoot_way", shootWay);
            }

            public final void LJI(Object value, String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                ((HashMap) this.LIZIZ).put(key, value.toString());
            }

            public final void LJII(String key, String value) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                ((HashMap) this.LIZIZ).put(key, value);
            }
        }

        @JvmStatic
        public static EventBuilder LIZ(CreationData creationData) {
            Intrinsics.checkNotNullParameter(creationData, "creationData");
            return new EventBuilder(creationData);
        }
    }
}
