package com.bytedance.unisus.uniservice.security;

import com.bytedance.unisus.uniservice.IUnisusService;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public interface ISecurityService extends IUnisusService {
    void degradeACTrie();

    UnisusSecurityMaskResult detectAndMaskSensitiveWords(String str);

    ArrayList<UnisusSecuritySearchResult> detectSensitiveWords(String str);

    String getSHA256EncryptedString(String str, byte[] bArr);

    boolean init(String[] strArr, byte[] bArr, byte[] bArr2);

    boolean isReady();

    int patchFiles(String str, String str2, String str3, String str4);

    void releaseACTrie();
}
