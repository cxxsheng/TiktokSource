package com.ss.android.ugc.awemepushapi;

import com.ss.android.ugc.awemepushapi.dynamic.BasePushDynamicData;
import java.util.ArrayList;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public interface IPushPermissionGuideData {
    PushGuideMessage LIZIZ();

    long LJFF();

    PermissionScene LJII();

    String LJIIIIZZ();

    String LJIILIIL();

    String LJIILL();

    String LJIIZILJ();

    void LJJ();

    <T> T LJJIIJ(Class<T> cls);

    int LJJIIZ();

    ArrayList<String> LJJIIZI();

    JSONObject LJJIJIIJIL();

    String LJJIJIL();

    String LJJIJL();

    boolean LJJIZ();

    boolean LJJJ();

    String LJJJIL();

    String LJJJJI();

    ArrayList<String> LJJJJLL();

    boolean LJJJLL();

    int LJJJLZIJ();

    String LJJLIIIJILLIZJL();

    String LJJLIIIJJI();

    void LJJLIIIJL();

    String getContent();

    Map<String, Object> getData();

    String getEnterFrom();

    Map<String, Object> getExtraData();

    long getGroupId();

    String getImageUrl();

    ArrayList<BasePushDynamicData> getLayoutInfo();

    String getPositiveBtnText();

    String getSender();

    String getTitle();
}
