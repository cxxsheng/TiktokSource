package com.bytedance.im.core.dependency.dao;

import android.util.Pair;
import com.bytedance.im.core.db.model.TableSchema;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public interface IIMMsgKvDao {
    int LJJJJL();

    Map<String, String> batchGet(Map<String, String> map);

    boolean delete(String str, String str2);

    String get(String str, String str2);

    List<Pair<String, String>> get(String str);

    String getCreator();

    String[] getIndexCreator();

    TableSchema getTableSchema();

    boolean insertOrUpdate(String str, String str2, String str3);

    /* renamed from: com.bytedance.im.core.dependency.dao.IIMMsgKvDao$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static TableSchema $default$getTableSchema(IIMMsgKvDao iIMMsgKvDao) {
            return new TableSchema("", Collections.emptyMap(), Collections.emptyMap(), Collections.emptyMap(), "");
        }
    }
}
