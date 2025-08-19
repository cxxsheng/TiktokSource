package com.bytedance.minigame.merge.appbase.json;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.utils.NativeDimenUtil;
import java.util.Arrays;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class Constraints {
    public static JsonFieldConstraint REQUIRED = new JsonFieldConstraint() { // from class: com.bytedance.minigame.merge.appbase.json.Constraints.1
        @Override // com.bytedance.minigame.merge.appbase.json.JsonFieldConstraint
        public <T> T checkConstraint(JSONObject jSONObject, String str, Class<T> cls, T t2, T t3) throws JsonFieldConstraintException {
            if (jSONObject != null && jSONObject.has(str)) {
                return t3;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("miss required json field: ");
            sb.append(str);
            throw new JsonFieldConstraintException(this, str, StringBuilderCache.release(sb));
        }
    };
    public static JsonFieldConstraint NO_CAST = new JsonFieldConstraint() { // from class: com.bytedance.minigame.merge.appbase.json.Constraints.2
        @Override // com.bytedance.minigame.merge.appbase.json.JsonFieldConstraint
        public <T> T checkConstraint(JSONObject jSONObject, String str, Class<T> cls, T t2, T t3) throws JsonFieldConstraintException {
            Object objOpt;
            if (jSONObject != null && (objOpt = jSONObject.opt(str)) != null && objOpt.getClass() != cls) {
                throw new JsonFieldConstraintException(this, str, null);
            }
            return t3;
        }
    };
    public static JsonFieldConstraint DIMENSION_RX = new JsonFieldConstraint() { // from class: com.bytedance.minigame.merge.appbase.json.Constraints.3
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.bytedance.minigame.merge.appbase.json.JsonFieldConstraint
        public <T> T checkConstraint(JSONObject jSONObject, String str, Class<T> cls, T t2, T t3) throws JsonFieldConstraintException {
            if (t3 == 0) {
                return null;
            }
            if (cls.isAssignableFrom(Integer.TYPE) && (t3 instanceof Number)) {
                return (T) Integer.valueOf(NativeDimenUtil.convertRxToPx(((Number) t3).doubleValue()));
            }
            throw new JsonFieldConstraintException(this, str, null);
        }
    };

    public static class ValidValues implements JsonFieldConstraint {
        public Integer[] validInts;
        public String[] validStrings;

        public ValidValues(Integer[] numArr, String[] strArr) {
            this.validInts = numArr;
            this.validStrings = strArr;
        }

        @Override // com.bytedance.minigame.merge.appbase.json.JsonFieldConstraint
        public <T> T checkConstraint(JSONObject jSONObject, String str, Class<T> cls, T t2, T t3) throws JsonFieldConstraintException {
            Integer[] numArr;
            String[] strArr;
            if (cls != Integer.class && cls != Integer.TYPE) {
                if (cls == String.class && (t3 instanceof String) && (strArr = this.validStrings) != null && Arrays.asList(strArr).contains(t3)) {
                    return t3;
                }
            } else if ((t3 instanceof Integer) && (numArr = this.validInts) != null && Arrays.asList(numArr).contains(t3)) {
                return t3;
            }
            throw new JsonFieldConstraintException(this, str, null);
        }
    }

    public static class IntRange implements JsonFieldConstraint {
        public boolean includeMax;
        public boolean includeMin;
        public int maxValue;
        public int minValue;

        public IntRange(int i, int i2, boolean z, boolean z2) {
            this.minValue = i;
            this.maxValue = i2;
            this.includeMin = z;
            this.includeMax = z2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.bytedance.minigame.merge.appbase.json.JsonFieldConstraint
        public <T> T checkConstraint(JSONObject jSONObject, String str, Class<T> cls, T t2, T t3) throws JsonFieldConstraintException {
            int i;
            int i2;
            if (cls != Integer.class && cls != Integer.TYPE) {
                return t3;
            }
            if (t3 instanceof Integer) {
                int iIntValue = ((Integer) t3).intValue();
                if (this.includeMin) {
                    i = this.minValue;
                } else {
                    i = this.minValue + 1;
                }
                if (iIntValue >= i) {
                    if (this.includeMax) {
                        i2 = this.maxValue;
                    } else {
                        i2 = this.maxValue - 1;
                    }
                    if (iIntValue <= i2) {
                        return t3;
                    }
                }
            }
            throw new JsonFieldConstraintException(this, str, null);
        }
    }
}
