package com.ss.android.ugc.aweme.im.sdk.chat.net;

import X.C1754050vdY;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.chat.net.ExamReportApi;
import com.ss.android.ugc.aweme.im.sdk.model.SharkResponse;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.HashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes24.dex */
public interface ExamReportApi {
    public static final Companion LIZ = Companion.LIZ;

    @GET("im/user/mark/exam/")
    Observable<SharkResponse> report(@Query("exam_id") int i, @Query("sub_id") int i2, @Query("type") int i3, @Query("exam_result") int i4, @Query("try_times") int i5);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<ExamReportApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(328));

        public static void LIZJ() {
            int i;
            int i2;
            int i3;
            Set<String> stringSet = C1754050vdY.LJ().LIZ.getStringSet("key_im_exam_need_cold_launch", null);
            if (stringSet != null && !stringSet.isEmpty()) {
                for (String str : stringSet) {
                    if (str != null) {
                        try {
                            int i4 = 0;
                            String[] strArr = (String[]) new Regex("_").split(str, 0).toArray(new String[0]);
                            if (strArr.length > 0) {
                                i = Integer.parseInt(strArr[0]);
                            } else {
                                i = 0;
                            }
                            if (strArr.length > 1) {
                                i2 = Integer.parseInt(strArr[1]);
                            } else {
                                i2 = 0;
                            }
                            if (strArr.length > 2) {
                                i3 = Integer.parseInt(strArr[2]);
                            } else {
                                i3 = 0;
                            }
                            if (strArr.length > 3) {
                                i4 = Integer.parseInt(strArr[3]);
                            }
                            LIZIZ(i, i2, i3, i4);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.ne.exa", "rexa1pasifnee", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }
            }
            C1754050vdY.LJ().LIZ.storeStringSet("key_im_exam_need_cold_launch", null);
        }

        public static void LIZ(int i, int i2, int i3, int i4) {
            Set<String> stringSet = C1754050vdY.LJ().LIZ.getStringSet("key_im_exam_need_cold_launch", null);
            if (stringSet == null) {
                stringSet = new HashSet<>();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append('_');
            sb.append(i2);
            sb.append('_');
            sb.append(i3);
            sb.append('_');
            sb.append(i4);
            String strRelease = StringBuilderCache.release(sb);
            if (!stringSet.contains(strRelease)) {
                stringSet.add(strRelease);
            }
            C1754050vdY.LJ().LIZ.storeStringSet("key_im_exam_need_cold_launch", stringSet);
        }

        public static void LIZIZ(final int i, final int i2, final int i3, final int i4) {
            String strValueOf = String.valueOf(i);
            if (i3 == 1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i);
                sb.append('_');
                sb.append(i2);
                strValueOf = StringBuilderCache.release(sb);
            }
            ExamReportApi value = LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            Single.fromObservable(value.report(i, i2, i3, i4, C1754050vdY.LJ().LJJ(strValueOf))).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<SharkResponse>() { // from class: X.0mAq
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    ExamReportApi.Companion companion = ExamReportApi.Companion.LIZ;
                    ExamReportApi.Companion.LIZ(i, i2, i3, i4);
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(SharkResponse sharkResponse) {
                    Long lLJJLIIIJLJLI;
                    SharkResponse it = sharkResponse;
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (it.status_code != 0) {
                        ExamReportApi.Companion companion = ExamReportApi.Companion.LIZ;
                        ExamReportApi.Companion.LIZ(i, i2, i3, i4);
                    } else {
                        if (i4 != 1) {
                            return;
                        }
                        if (it.LJJLIIIJLJLI() != null && ((lLJJLIIIJLJLI = it.LJJLIIIJLJLI()) == null || lLJJLIIIJLJLI.longValue() != -1)) {
                            C1754050vdY.LJ().LJJZZI(i3, i, it.LJJLIIIJLJLI().longValue() * 1000);
                        } else {
                            C1754050vdY.LJ().LJJZZI(i3, i, -1L);
                        }
                    }
                }
            });
        }
    }
}
