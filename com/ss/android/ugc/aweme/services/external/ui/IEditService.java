package com.ss.android.ugc.aweme.services.external.ui;

import android.app.Activity;
import android.content.Context;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.sticker.data.LiveNoticeStruct;
import kotlin.Deprecated;

/* loaded from: classes9.dex */
public interface IEditService {
    @Deprecated(message = "请使用creation 通过ComposerService打开编辑页")
    void startEdit(Context context, EditConfig editConfig);

    @Deprecated(message = "请使用creation 通过ComposerService打开编辑页")
    void startEdit(Context context, EditConfig editConfig, ShareConfig shareConfig);

    @Deprecated(message = "请使用creation 通过ComposerService打开编辑页")
    void startEditForLiveNotice(Activity activity, EditConfig editConfig, UrlModel urlModel, LiveNoticeStruct liveNoticeStruct);

    @Deprecated(message = "请使用creation 通过ComposerService打开编辑页")
    void startEditWithComposer(Context context, EditConfig editConfig);

    void startTextEdit(Context context, EditConfig editConfig);
}
