package com.ss.android.ugc.aweme.profile.tab.mention.privacy;

import X.C371790Eb8;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import kotlin.coroutines.Continuation;

/* loaded from: classes54.dex */
public interface IMentionItemPrivacyService {
    @GET("/aweme/v1/mentioned/item/edit/")
    Object changePrivacy(@Query("item_id") String str, @Query("action") int i, @Query("sec_user_id") String str2, Continuation<? super C371790Eb8> continuation);
}
