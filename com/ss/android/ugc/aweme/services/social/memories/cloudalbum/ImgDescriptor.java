package com.ss.android.ugc.aweme.services.social.memories.cloudalbum;

import java.io.File;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* loaded from: classes5.dex */
public interface ImgDescriptor {

    public static final class DefaultImpls {
    }

    Object decrypt(String str, CoroutineScope coroutineScope, Job job, Continuation<? super File> continuation);

    Object getEncryptedFile(Continuation<? super File> continuation);
}
