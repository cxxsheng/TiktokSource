package com.bytedance.ttcjpaysdk.code.common.api;

/* loaded from: classes35.dex */
public interface IStorageAbility extends IHostAbility {
    boolean setStorageItem(String str, Object obj, Long l, String str2, String str3);

    public static final class DefaultImpls {
        public static /* synthetic */ boolean setStorageItem$default(IStorageAbility iStorageAbility, String str, Object obj, Long l, String str2, String str3, int i, Object obj2) {
            String str4 = str2;
            Long l2 = l;
            if (obj2 == null) {
                if ((i & 4) != 0) {
                    l2 = null;
                }
                String str5 = "";
                if ((i & 8) != 0) {
                    str4 = "";
                }
                if ((i & 16) == 0) {
                    str5 = str3;
                }
                return iStorageAbility.setStorageItem(str, obj, l2, str4, str5);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setStorageItem");
        }
    }
}
