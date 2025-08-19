package com.ss.android.ugc.aweme.draft.repository;

import java.io.IOException;

/* loaded from: classes2.dex */
public final class DraftDatabaseSaveException extends IOException {
    public long databaseCode;

    public final long getDatabaseCode() {
        return this.databaseCode;
    }

    public DraftDatabaseSaveException(long j, String str) {
        super(str);
        this.databaseCode = j;
    }

    public DraftDatabaseSaveException(String str, Throwable th) {
        super(str, th);
        this.databaseCode = -1L;
    }
}
