package com.ss.android.ugc.aweme.im.sdk.common;

import com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment;
import java.io.Serializable;

/* loaded from: classes54.dex */
public interface IFragmentProvider<T extends IMBaseFragment> extends Serializable {
    T newFragment();
}
