package com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.presenter;

import X.AbstractC1661980tF3;
import X.C0LW9;
import X.C1656680t6V;
import X.C1661510tEI;
import Y.AConsumerS120S0100000_33;
import android.os.SystemClock;
import android.util.LruCache;
import androidx.core.math.MathUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.model.MusicProgressParams;
import com.ss.android.ugc.aweme.horizon.music.MusicBeatsFetcher;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.MusicImageBeatsStruct;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class PhotosMusicBeatsDriver extends AbstractC1661980tF3 implements Observer<MusicProgressParams> {
    public float[] e;
    public Disposable f;
    public final String g;
    public long h;
    public int i;
    public float j;

    @Override // X.InterfaceC1661760tEh
    public final boolean LLIIZ() {
        float[] fArr;
        if ((!this.a.dl1()) && (fArr = this.e) != null && fArr.length != 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1661760tEh
    public final void unbind() {
        Disposable disposable = this.f;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        this.e = null;
    }

    @Override // X.InterfaceC1661760tEh
    public long LLIL() {
        float f;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.h;
        long j2 = -1;
        if (j <= jElapsedRealtime) {
            float[] fArr = this.e;
            if (fArr != null && fArr.length > 1) {
                int length = (this.i + 1) % fArr.length;
                this.i = length;
                j2 = length > 0 ? (long) ((fArr[length] - fArr[length - 1]) * 1000.0f) : (long) (fArr[0] * 1000.0f);
            }
        } else if (j <= this.c + jElapsedRealtime) {
            float[] fArr2 = this.e;
            if (fArr2 != null && fArr2.length > 1) {
                int length2 = (this.i + 1) % fArr2.length;
                this.i = length2;
                long j3 = j - jElapsedRealtime;
                if (length2 > 0) {
                    f = fArr2[length2] - fArr2[length2 - 1];
                } else {
                    f = fArr2[0];
                }
                j2 = j3 + ((long) (f * 1000.0f));
            }
        } else {
            j2 = j - jElapsedRealtime;
        }
        long jClamp = MathUtils.clamp(j2, this.c, this.d);
        if (this.a.bl1()) {
            return (long) (jClamp / C1656680t6V.LIZ.LIZ());
        }
        return jClamp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotosMusicBeatsDriver(C1661510tEI mSlidesItemViewModel) {
        super(mSlidesItemViewModel);
        Intrinsics.checkNotNullParameter(mSlidesItemViewModel, "mSlidesItemViewModel");
        this.g = "SlidesPhotosDriver";
    }

    public final void LIZ(float[] fArr) {
        int i = 0;
        if (fArr.length != 0) {
            this.e = new float[fArr.length];
            int length = fArr.length;
            int i2 = 0;
            while (i < length) {
                float f = fArr[i];
                int i3 = i2 + 1;
                try {
                    float[] fArr2 = this.e;
                    if (fArr2 != null) {
                        fArr2[i2] = f / 1000.0f;
                    }
                } catch (IndexOutOfBoundsException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.ui.pho3.pre.pho61", "bibea4", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                }
                i++;
                i2 = i3;
            }
        }
    }

    @Override // X.AbstractC1661980tF3, X.InterfaceC1661760tEh
    public final void bind(Aweme aweme) {
        Music music;
        MusicImageBeatsStruct musicImageBeatsStruct;
        List<String> urlList;
        String str;
        String aid;
        float[] fArrLIZ;
        super.bind(aweme);
        if (aweme != null && (music = aweme.getMusic()) != null && (musicImageBeatsStruct = music.musicImageBeats) != null) {
            String str2 = musicImageBeatsStruct.musicImageBeatsRaw;
            if (str2 != null) {
                C0LW9 c0lw9 = (C0LW9) GsonUtil.fromJson(str2, C0LW9.class);
                if (c0lw9 != null && (fArrLIZ = c0lw9.LIZ()) != null) {
                    LIZ(fArrLIZ);
                    String str3 = this.g;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(" on Bind Beats: ");
                    sb.append(ArraysKt___ArraysKt.joinToString$default(fArrLIZ, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
                    ALog.i(str3, StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("on Bind Beats: ");
                    sb2.append(ArraysKt___ArraysKt.joinToString$default(fArrLIZ, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
                    StringBuilderCache.release(sb2);
                    return;
                }
                return;
            }
            UrlModel urlModel = musicImageBeatsStruct.musicImageBeatsUrl;
            if (urlModel == null || (urlList = urlModel.getUrlList()) == null || (str = urlList.get(0)) == null) {
                return;
            }
            LruCache<String, C0LW9> lruCache = MusicBeatsFetcher.LIZ;
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            this.f = MusicBeatsFetcher.LIZ(str, aid).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 201), 32));
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        MusicProgressParams musicProgressParams = (MusicProgressParams) obj;
        String str = this.b;
        String str2 = null;
        if (musicProgressParams != null) {
            str2 = musicProgressParams.LIZ;
        }
        if (StringUtils.equal(str, str2) && musicProgressParams != null) {
            Long lValueOf = Long.valueOf(musicProgressParams.LIZIZ);
            Long lValueOf2 = Long.valueOf(musicProgressParams.LIZJ);
            if (lValueOf != null && lValueOf2 != null) {
                long jLongValue = lValueOf.longValue();
                long jLongValue2 = lValueOf2.longValue();
                float f = jLongValue;
                float f2 = f / 1000.0f;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                float[] fArr = this.e;
                if (fArr != null) {
                    int iBinarySearch = Arrays.binarySearch(fArr, f2);
                    this.i = iBinarySearch;
                    if (iBinarySearch >= 0) {
                        int i = iBinarySearch + 1;
                        if (i >= fArr.length) {
                            this.i = 0;
                            float f3 = fArr[0];
                            this.j = f3;
                            this.h = (jLongValue2 - jLongValue) + ((long) (f3 * 1000.0f)) + jElapsedRealtime;
                        } else {
                            this.i = i;
                            float f4 = fArr[i];
                            this.j = f4;
                            this.h = (((long) (f4 * 1000.0f)) - jLongValue) + jElapsedRealtime;
                        }
                    } else {
                        int i2 = (-1) - iBinarySearch;
                        if (i2 >= fArr.length) {
                            this.i = 0;
                            float f5 = fArr[0];
                            this.j = f5;
                            this.h = (jLongValue2 - jLongValue) + ((long) (f5 * 1000.0f)) + jElapsedRealtime;
                        } else {
                            if ((fArr[i2] * 1000.0f) - f < this.c) {
                                i2++;
                            }
                            if (i2 >= fArr.length) {
                                this.i = 0;
                                float f6 = fArr[0];
                                this.j = f6;
                                this.h = (jLongValue2 - jLongValue) + ((long) (f6 * 1000.0f)) + jElapsedRealtime;
                            } else {
                                this.i = i2;
                                float f7 = fArr[i2];
                                this.j = f7;
                                this.h = (((long) (f7 * 1000.0f)) - jLongValue) + jElapsedRealtime;
                            }
                        }
                    }
                }
                String str3 = this.g;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DriverInstance ");
                sb.append(hashCode());
                sb.append(": ID ");
                sb.append(this.b);
                sb.append(" Now progress ");
                sb.append(jLongValue);
                sb.append(" of ");
                sb.append(jLongValue2);
                sb.append(" with next Beat: ");
                sb.append(this.j);
                sb.append(" in ");
                sb.append(this.h);
                sb.append(", with ");
                sb.append(this.h - jElapsedRealtime);
                sb.append(" millis left");
                ALog.i(str3, StringBuilderCache.release(sb));
            }
        }
    }
}
