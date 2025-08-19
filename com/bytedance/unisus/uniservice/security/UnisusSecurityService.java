package com.bytedance.unisus.uniservice.security;

import android.content.Context;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes4.dex */
public final class UnisusSecurityService implements ISecurityService {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    private final native boolean buildSensitiveAcAutomatonNative(String[] strArr, byte[] bArr, byte[] bArr2);

    private final native void degradeACTrieNative();

    private final native UnisusSecurityMaskResult detectAndMaskSensitiveWordsNative(String str);

    private final native UnisusSecuritySearchResult[] detectSensitiveWordsNative(String str);

    private final native String getSHA256EncryptedStringNative(String str, byte[] bArr);

    private final native void initSecurityNative();

    private final native boolean isReadyNative();

    private final native int patchFilesNative(String str, String str2, String str3, String str4);

    private final native void releaseACTrieNative();

    @Override // com.bytedance.unisus.uniservice.security.ISecurityService
    public void degradeACTrie() {
        degradeACTrieNative();
    }

    @Override // com.bytedance.unisus.uniservice.security.ISecurityService
    public void releaseACTrie() {
        releaseACTrieNative();
    }

    @Override // com.bytedance.unisus.uniservice.security.ISecurityService
    public boolean isReady() {
        return isReadyNative();
    }

    public UnisusSecurityService(Context context) {
        initSecurityNative();
    }

    @Override // com.bytedance.unisus.uniservice.security.ISecurityService
    public UnisusSecurityMaskResult detectAndMaskSensitiveWords(String str) {
        if (!StringsKt__StringsKt.isBlank(str)) {
            return detectAndMaskSensitiveWordsNative(str);
        }
        return null;
    }

    @Override // com.bytedance.unisus.uniservice.security.ISecurityService
    public ArrayList<UnisusSecuritySearchResult> detectSensitiveWords(String str) {
        ArrayList<UnisusSecuritySearchResult> arrayList = new ArrayList<>();
        if (!StringsKt__StringsKt.isBlank(str)) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, detectSensitiveWordsNative(str));
        }
        return arrayList;
    }

    @Override // com.bytedance.unisus.uniservice.security.ISecurityService
    public String getSHA256EncryptedString(String str, byte[] bArr) {
        return getSHA256EncryptedStringNative(str, bArr);
    }

    @Override // com.bytedance.unisus.uniservice.security.ISecurityService
    public boolean init(String[] strArr, byte[] bArr, byte[] bArr2) {
        return buildSensitiveAcAutomatonNative(strArr, bArr, bArr2);
    }

    @Override // com.bytedance.unisus.uniservice.security.ISecurityService
    public int patchFiles(String str, String str2, String str3, String str4) {
        return patchFilesNative(str, str2, str3, str4);
    }
}
