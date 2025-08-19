package com.ss.android.ugc.aweme.local_test.services;

import com.ss.android.ugc.aweme.local_test.model.livetest.ResponseData;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public interface ILiveTestService {
    ResponseData<String> closeAnnieXTags(String str);

    ResponseData<String> enableDevtool(String str);

    ResponseData<String> envSwitch(String str);

    ResponseData<String> getAppInfo();

    ResponseData<String> handleCallMethod(String str);

    Object handleLiveAction(String str, String str2, Continuation<? super ResponseData<String>> continuation);

    ResponseData<String> handleLiveTestBatch(String str);

    ResponseData<String> isAccountLogin();

    ResponseData<String> loginAccount(String str);

    ResponseData<String> logoutAccount();

    ResponseData<String> mockLiveSetting(String str);

    ResponseData<String> openLiveSchema(String str);

    ResponseData<String> openLiveTestTag(String str);

    ResponseData<String> previewInsert(String str);

    ResponseData<String> publishJsbEvent(String str);

    ResponseData<String> queryEnv();

    ResponseData<String> screenshoots();

    ResponseData<String> uploadAlog(String str);
}
