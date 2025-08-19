package com.bytedance.minigame.merge.appbase.media.chooser.data;

import android.app.LoaderManager;
import android.content.Context;
import android.content.CursorLoader;
import android.content.Loader;
import android.database.Cursor;
import android.os.Bundle;
import android.provider.MediaStore;
import com.bytedance.minigame.merge.appbase.media.BdpFolder;
import com.bytedance.minigame.merge.appbase.media.BdpMediaEntity;
import com.ss.android.ugc.aweme.R;
import java.io.File;
import java.util.ArrayList;

/* loaded from: classes30.dex */
public class BdpMediaLoader implements LoaderManager.LoaderCallbacks {
    public String[] MEDIA_PROJECTION = {"_data", "_display_name", "date_added", "media_type", "_size", "_id", "parent"};
    public Context mContext;
    public BdpMediaLoadCallback mLoadCallback;

    @Override // android.app.LoaderManager.LoaderCallbacks
    public void onLoaderReset(Loader loader) {
    }

    public BdpMediaLoader(Context context, BdpMediaLoadCallback bdpMediaLoadCallback) {
        this.mContext = context;
        this.mLoadCallback = bdpMediaLoadCallback;
    }

    @Override // android.app.LoaderManager.LoaderCallbacks
    public Loader onCreateLoader(int i, Bundle bundle) {
        return new CursorLoader(this.mContext, MediaStore.Files.getContentUri("external"), this.MEDIA_PROJECTION, "media_type=1 OR media_type=3", null, "date_added DESC");
    }

    @Override // android.app.LoaderManager.LoaderCallbacks
    public void onLoadFinished(Loader loader, Object obj) {
        ArrayList<BdpFolder> arrayList = new ArrayList<>();
        BdpFolder bdpFolder = new BdpFolder(this.mContext.getResources().getString(R.string.__res_0x7f115c7d));
        arrayList.add(bdpFolder);
        BdpFolder bdpFolder2 = new BdpFolder(this.mContext.getResources().getString(R.string.__res_0x7f115ce5));
        arrayList.add(bdpFolder2);
        Cursor cursor = (Cursor) obj;
        if (cursor != null) {
            while (!cursor.isClosed() && cursor.moveToNext()) {
                String string = cursor.getString(cursor.getColumnIndexOrThrow("_data"));
                String string2 = cursor.getString(cursor.getColumnIndexOrThrow("_display_name"));
                long j = cursor.getLong(cursor.getColumnIndexOrThrow("date_added"));
                int i = cursor.getInt(cursor.getColumnIndexOrThrow("media_type"));
                long j2 = cursor.getLong(cursor.getColumnIndexOrThrow("_size"));
                int i2 = cursor.getInt(cursor.getColumnIndexOrThrow("_id"));
                if (j2 >= 1 && new File(string).exists()) {
                    String parentDirName = BdpMediaLoadHelper.getParentDirName(string);
                    BdpMediaEntity bdpMediaEntity = new BdpMediaEntity(string, string2, j, i, j2, i2, parentDirName);
                    bdpFolder.addMedias(bdpMediaEntity);
                    if (i == 3) {
                        bdpFolder2.addMedias(bdpMediaEntity);
                    }
                    int iHasDir = BdpMediaLoadHelper.hasDir(arrayList, parentDirName);
                    if (iHasDir != -1) {
                        arrayList.get(iHasDir).addMedias(bdpMediaEntity);
                    } else {
                        BdpFolder bdpFolder3 = new BdpFolder(parentDirName);
                        bdpFolder3.addMedias(bdpMediaEntity);
                        arrayList.add(bdpFolder3);
                    }
                }
            }
            cursor.close();
        }
        this.mLoadCallback.onLoadResult(arrayList);
    }
}
