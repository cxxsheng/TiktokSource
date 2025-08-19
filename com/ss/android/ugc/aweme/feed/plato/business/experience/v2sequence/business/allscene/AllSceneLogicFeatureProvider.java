package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.allscene;

import X.AbstractC8318036r;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.LogLogicFeatures;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.text.StringsKt___StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class AllSceneLogicFeatureProvider implements LogLogicFeatures {
    public static volatile AllSceneLogicFeatureProvider LIZIZ;

    public static AllSceneLogicFeatureProvider LIZIZ() {
        if (LIZIZ == null) {
            synchronized (AllSceneLogicFeatureProvider.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AllSceneLogicFeatureProvider();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.LogLogicFeatures
    public final List<AbstractC8318036r> LIZ() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new AbstractC8318036r() { // from class: X.036v
            public final String b = "video_play";
            public final C8324036x c = new AbstractC8302036b() { // from class: X.036x
            };
            public final String d = "request_id";
            public final int e = 14;

            @Override // X.InterfaceC886503Rs
            public final InterfaceC885603Rj LJI() {
                return this.c;
            }

            @Override // X.InterfaceC886503Rs
            public final String LJII() {
                return this.d;
            }

            @Override // X.AbstractC8318036r
            public final String LJIIIZ() {
                return this.b;
            }

            @Override // X.AbstractC8318036r
            public final void LJIIJ(long j, JSONObject jSONObject) throws JSONException {
                String strOptString;
                String strOptString2;
                String strOptString3;
                if (jSONObject == null || (strOptString = jSONObject.optString("request_id")) == null || (strOptString2 = jSONObject.optString("enter_from")) == null || (strOptString3 = jSONObject.optString("group_id")) == null) {
                    return;
                }
                C8324036x c8324036x = this.c;
                c8324036x.LIZIZ = strOptString2;
                c8324036x.LIZJ = strOptString3;
                int length = strOptString.length();
                int i = this.e;
                if (length >= i) {
                    this.a.LIZ(StringsKt___StringsKt.drop(strOptString, i));
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("enter_from", strOptString2);
                    jSONObject2.put("group_id", strOptString3);
                    jSONObject2.put("request_time", StringsKt___StringsKt.take(strOptString, this.e));
                    new AbstractC8318036r() { // from class: X.036w
                        public final String b = "";
                        public final C8325036y c = new AbstractC8302036b() { // from class: X.036y
                        };
                        public final String d = "request_time";

                        @Override // X.InterfaceC886503Rs
                        public final InterfaceC885603Rj LJI() {
                            return this.c;
                        }

                        @Override // X.InterfaceC886503Rs
                        public final String LJII() {
                            return this.d;
                        }

                        @Override // X.AbstractC8318036r
                        public final String LJIIIZ() {
                            return this.b;
                        }

                        @Override // X.AbstractC8318036r
                        public final void LJIIJ(long j2, JSONObject jSONObject3) {
                            String strOptString4;
                            String strOptString5;
                            String strOptString6;
                            if (jSONObject3 == null || (strOptString4 = jSONObject3.optString("request_time")) == null || (strOptString5 = jSONObject3.optString("enter_from")) == null || (strOptString6 = jSONObject3.optString("group_id")) == null) {
                                return;
                            }
                            C8325036y c8325036y = this.c;
                            c8325036y.LIZIZ = strOptString5;
                            c8325036y.LIZJ = strOptString6;
                            this.a.LIZ(strOptString4);
                        }
                    }.LJIIJ(j, jSONObject2);
                }
            }
        });
        arrayList.add(new AbstractC8318036r() { // from class: X.036M
            public final String b = "video_play";
            public final C036P c = new AbstractC8302036b() { // from class: X.036P
            };
            public final String d = Constants.APP_ID;

            @Override // X.InterfaceC886503Rs
            public final InterfaceC885603Rj LJI() {
                return this.c;
            }

            @Override // X.InterfaceC886503Rs
            public final String LJII() {
                return this.d;
            }

            @Override // X.AbstractC8318036r
            public final String LJIIIZ() {
                return this.b;
            }

            @Override // X.AbstractC8318036r
            public final void LJIIJ(long j, JSONObject jSONObject) {
                String strOptString;
                String strOptString2;
                if (jSONObject == null || (strOptString = jSONObject.optString("group_id")) == null || (strOptString2 = jSONObject.optString("enter_from")) == null) {
                    return;
                }
                C036P c036p = this.c;
                c036p.LIZIZ = strOptString2;
                c036p.LIZJ = strOptString;
                this.a.LIZ(Integer.valueOf(C036O.LIZ));
            }
        });
        arrayList.add(new AbstractC8318036r() { // from class: X.036N
            public final String b = "video_play";
            public final C036Q c = new AbstractC8302036b() { // from class: X.036Q
            };
            public final String d = "os_name";

            @Override // X.InterfaceC886503Rs
            public final InterfaceC885603Rj LJI() {
                return this.c;
            }

            @Override // X.InterfaceC886503Rs
            public final String LJII() {
                return this.d;
            }

            @Override // X.AbstractC8318036r
            public final String LJIIIZ() {
                return this.b;
            }

            @Override // X.AbstractC8318036r
            public final void LJIIJ(long j, JSONObject jSONObject) {
                String strOptString;
                String strOptString2;
                if (jSONObject == null || (strOptString = jSONObject.optString("group_id")) == null || (strOptString2 = jSONObject.optString("enter_from")) == null) {
                    return;
                }
                C036Q c036q = this.c;
                c036q.LIZIZ = strOptString2;
                c036q.LIZJ = strOptString;
                C886603Rt<Value> c886603Rt = this.a;
                int i = C036O.LIZ;
                c886603Rt.LIZ("android");
            }
        });
        return arrayList;
    }
}
