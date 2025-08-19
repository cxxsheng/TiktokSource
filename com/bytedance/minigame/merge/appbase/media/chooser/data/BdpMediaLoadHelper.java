package com.bytedance.minigame.merge.appbase.media.chooser.data;

import com.bytedance.minigame.merge.appbase.media.BdpFolder;
import java.io.File;
import java.util.ArrayList;

/* loaded from: classes30.dex */
public class BdpMediaLoadHelper {
    public static String getParentDirName(String str) {
        String[] strArrSplit = str.split(File.pathSeparator);
        if (strArrSplit.length >= 2) {
            return strArrSplit[strArrSplit.length - 2];
        }
        return "";
    }

    public static int hasDir(ArrayList<BdpFolder> arrayList, String str) {
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i).name.equals(str)) {
                return i;
            }
        }
        return -1;
    }
}
