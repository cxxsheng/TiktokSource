package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.viewmodel;

import X.C2130208Gb;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelKt;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import kotlin.Pair;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes18.dex */
public final class PreviewVideoPlayVM extends QViewModel {
    public final MutableLiveData<C2130208Gb> a = new MutableLiveData<>();
    public final MutableLiveData<Pair<String, PlayerFirstFrameEvent>> b = new MutableLiveData<>();
    public final MutableLiveData<String> c = new MutableLiveData<>();
    public final MutableLiveData<Pair<String, MediaError>> d = new MutableLiveData<>();
    public final MutableLiveData<Pair<String, Boolean>> e = new MutableLiveData<>();
    public final MutableLiveData<Boolean> f = new MutableLiveData<>(Boolean.FALSE);

    public final void Yk1(String str) {
        boolean z;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            this.a.setValue(new C2130208Gb(false, null, "视频不可用"));
        } else {
            BuildersKt__Builders_commonKt.launch$default(QViewModelKt.getViewModelScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new PreviewVideoPlayVM$tryUpdateAweme$1(str, this, null), 2, null);
        }
    }
}
