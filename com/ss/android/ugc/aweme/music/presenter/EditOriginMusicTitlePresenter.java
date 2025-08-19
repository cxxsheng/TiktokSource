package com.ss.android.ugc.aweme.music.presenter;

import X.C1343970ky8;
import X.InterfaceC1343990kyA;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.music.ui.EditOriginMusicTitleActivity;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;

/* loaded from: classes22.dex */
public final class EditOriginMusicTitlePresenter {
    public final InterfaceC1343990kyA LIZ;

    public interface MusicTitleApi {
        @FormUrlEncoded
        @POST("/aweme/v1/music/update/")
        Observable<C1343970ky8> alterMusicTitle(@Field("music_id") String str, @Field(MiPushMessage.KEY_TITLE) String str2);
    }

    public EditOriginMusicTitlePresenter(InterfaceC1343990kyA interfaceC1343990kyA) {
        this.LIZ = interfaceC1343990kyA;
    }

    public final void LIZ(String str, String str2) {
        ((MusicTitleApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(MusicTitleApi.class)).alterMusicTitle(str, str2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<C1343970ky8>() { // from class: X.0ky7
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable disposable) {
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable th) {
                Object obj = this.a.LIZ;
                if (obj == null) {
                    return;
                }
                AmeActivity ameActivity = (AmeActivity) obj;
                ameActivity.dismissProgressDialog();
                if (!TextUtils.isEmpty("")) {
                    DmtToast.makeNeutralToast(ameActivity, "").show();
                }
            }

            @Override // io.reactivex.Observer
            public final void onNext(C1343970ky8 c1343970ky8) {
                C1343970ky8 c1343970ky82 = c1343970ky8;
                Object obj = this.a.LIZ;
                if (obj != null) {
                    if (c1343970ky82.LIZ == 0) {
                        EditOriginMusicTitleActivity editOriginMusicTitleActivity = (EditOriginMusicTitleActivity) obj;
                        editOriginMusicTitleActivity.dismissProgressDialog();
                        Intent intent = new Intent();
                        intent.putExtra("MUSIC_TITLE", editOriginMusicTitleActivity.d);
                        editOriginMusicTitleActivity.setResult(-1, intent);
                        editOriginMusicTitleActivity.finish();
                        return;
                    }
                    String str3 = c1343970ky82.LIZIZ;
                    AmeActivity ameActivity = (AmeActivity) obj;
                    ameActivity.dismissProgressDialog();
                    if (TextUtils.isEmpty(str3)) {
                        return;
                    }
                    DmtToast.makeNeutralToast(ameActivity, str3).show();
                }
            }
        });
    }
}
