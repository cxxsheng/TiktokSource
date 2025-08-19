package com.ss.android.ugc.aweme.feed.service;

import android.app.Activity;
import android.os.Bundle;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import kotlin.jvm.functions.Function2;

/* loaded from: classes2.dex */
public interface IStickerRecordService {
    void startRecordFromBottomBar(Activity activity, ArrayList<NewFaceStickerBean> arrayList, Music music, String str, String str2, String str3);

    void startRecordSticker(Activity activity, ArrayList<NewFaceStickerBean> arrayList, Music music, int i);

    void startRecordSticker(Activity activity, ArrayList<NewFaceStickerBean> arrayList, Music music, int i, RecordConfig recordConfig, Function2<String, Effect, Void> function2);

    void startRecordSticker(Activity activity, ArrayList<NewFaceStickerBean> arrayList, Music music, int i, RecordConfig recordConfig, Function2<String, Effect, Void> function2, Bundle bundle);

    void startRecordSticker(Activity activity, ArrayList<NewFaceStickerBean> arrayList, Music music, int i, Function2<String, Effect, Void> function2);
}
