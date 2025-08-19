package com.bytedance.ies.popviewmanager;

import X.AbstractC19823412aT;
import X.C11ED;
import X.C19527511Li;
import X.C19821312a8;
import X.C19821412a9;
import X.C19822912aO;
import X.C19823312aS;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.ALambdaS132S1000000_39;

/* loaded from: classes35.dex */
public final class DynamicCondition {

    @SerializedName("condition_type")
    public int conditionType;
    public transient AbstractC19823412aT realCondition;

    @SerializedName("next_to_show_avoid_ids")
    public List<String> nextToShowAvoidIds = new ArrayList();

    @SerializedName("first_to_show_coexist_ids")
    public List<String> firstToShowCoexistIds = new ArrayList();

    public static /* synthetic */ void getConditionType$annotations() {
    }

    public final int getConditionType() {
        return this.conditionType;
    }

    public final List<String> getFirstToShowCoexistIds() {
        return this.firstToShowCoexistIds;
    }

    public final List<String> getNextToShowAvoidIds() {
        return this.nextToShowAvoidIds;
    }

    public final AbstractC19823412aT getRealCondition() {
        return this.realCondition;
    }

    private final void checkLegality() {
        List<String> list;
        List<String> list2 = this.nextToShowAvoidIds;
        if ((list2 != null && !list2.isEmpty() && this.conditionType != 3) || ((list = this.firstToShowCoexistIds) != null && !list.isEmpty() && this.conditionType != 2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("condition check legality failed, conditionType: ");
            sb.append(this.conditionType);
            sb.append(", nextToShowAvoids: ");
            sb.append(this.nextToShowAvoidIds);
            sb.append(", firstToShowCoexist: ");
            sb.append(this.firstToShowCoexistIds);
            String strRelease = StringBuilderCache.release(sb);
            C19527511Li.LIZ(new ALambdaS132S1000000_39(strRelease, 12));
            PopViewManager popViewManager = PopViewManager.LIZ;
            popViewManager.getClass();
            if (PopViewManager.LIZIZ().LIZIZ) {
                popViewManager.getClass();
                C19527511Li.LIZIZ(PopViewManager.LIZJ(), strRelease);
            }
        }
    }

    public final AbstractC19823412aT toCondition$popview_release() {
        AbstractC19823412aT c19821312a8;
        AbstractC19823412aT abstractC19823412aT = this.realCondition;
        if (abstractC19823412aT != null) {
            return abstractC19823412aT;
        }
        checkLegality();
        int i = this.conditionType;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            c19821312a8 = C11ED.LIZJ;
                        } else {
                            c19821312a8 = C19823312aS.LIZ;
                        }
                    } else {
                        List<String> list = this.nextToShowAvoidIds;
                        if (list != null) {
                            String[] strArr = (String[]) list.toArray(new String[0]);
                            c19821312a8 = new C19821412a9((String[]) Arrays.copyOf(strArr, strArr.length));
                        } else {
                            c19821312a8 = C19822912aO.LIZJ;
                        }
                    }
                } else {
                    List<String> list2 = this.firstToShowCoexistIds;
                    if (list2 != null) {
                        String[] strArr2 = (String[]) list2.toArray(new String[0]);
                        c19821312a8 = new C19821312a8((String[]) Arrays.copyOf(strArr2, strArr2.length));
                    } else {
                        c19821312a8 = C11ED.LIZJ;
                    }
                }
            } else {
                c19821312a8 = C19822912aO.LIZJ;
            }
        } else {
            c19821312a8 = C11ED.LIZJ;
        }
        this.realCondition = c19821312a8;
        return c19821312a8;
    }

    public final void setConditionType(int i) {
        this.conditionType = i;
    }

    public final void setFirstToShowCoexistIds(List<String> list) {
        this.firstToShowCoexistIds = list;
    }

    public final void setNextToShowAvoidIds(List<String> list) {
        this.nextToShowAvoidIds = list;
    }

    public final void setRealCondition(AbstractC19823412aT abstractC19823412aT) {
        this.realCondition = abstractC19823412aT;
    }
}
