package com.bytedance.bpea.entry.api.content.provider;

import android.content.ContentProviderOperation;
import android.content.ContentProviderResult;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public interface BPEAContentResolver {

    public interface ApplyBatch {
        ContentProviderResult[] applyBatch(ArrayList<ContentProviderOperation> arrayList);
    }

    public interface Delete {
        int delete(Bundle bundle);

        int delete(String str, String[] strArr);
    }

    public interface Insert {
        Uri insert(ContentValues contentValues);

        Uri insert(ContentValues contentValues, Bundle bundle);
    }

    public interface Query {
        Cursor query(String[] strArr, Bundle bundle, CancellationSignal cancellationSignal);

        Cursor query(String[] strArr, String str, String[] strArr2, String str2);

        Cursor query(String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal);
    }

    public interface Update {
        int update(ContentValues contentValues, Bundle bundle);

        int update(ContentValues contentValues, String str, String[] strArr);
    }
}
