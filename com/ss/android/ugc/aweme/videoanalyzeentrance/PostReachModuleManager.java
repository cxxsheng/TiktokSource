package com.ss.android.ugc.aweme.videoanalyzeentrance;

import X.C083300Cu;
import X.C0G0D;
import X.C0GAV;
import X.C0GAW;
import X.C19512111Fk;
import X.C21629519e6;
import X.C2255491D9s;
import X.C2264081Dcp;
import X.C2264131Dcu;
import X.C2264171Dcy;
import X.C2264291DdA;
import X.C996940bwP;
import X.InterfaceC2264181Dcz;
import X.InterfaceC550250LbI;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.videoanalyzeentrance.PostReachModuleManager;
import com.ss.ugc.aweme.BottomToolBar;
import com.ss.ugc.aweme.CreatorDiagnoseSturct;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class PostReachModuleManager {
    public static final Set<String> LJ;
    public static final Set<String> LJFF;
    public final InterfaceC550250LbI LIZ;
    public WeakReference<Aweme> LIZIZ;
    public boolean LIZJ;
    public String LIZLLL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class ItemStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ItemStatus[] $VALUES;
        public static final ItemStatus CLICK;
        public static final ItemStatus NONE;
        public static final ItemStatus SHOW;

        public static EnumEntries<ItemStatus> getEntries() {
            return $ENTRIES;
        }

        public static ItemStatus[] values() {
            return (ItemStatus[]) $VALUES.clone();
        }

        static {
            ItemStatus itemStatus = new ItemStatus("NONE", 0);
            NONE = itemStatus;
            ItemStatus itemStatus2 = new ItemStatus("SHOW", 1);
            SHOW = itemStatus2;
            ItemStatus itemStatus3 = new ItemStatus("CLICK", 2);
            CLICK = itemStatus3;
            ItemStatus[] itemStatusArr = {itemStatus, itemStatus2, itemStatus3};
            $VALUES = itemStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(itemStatusArr);
        }

        public static ItemStatus valueOf(String str) {
            return (ItemStatus) Enum.valueOf(ItemStatus.class, str);
        }

        public ItemStatus(String str, int i) {
        }
    }

    static {
        new LinkedHashMap();
        LJ = new LinkedHashSet();
        LJFF = new LinkedHashSet();
    }

    public final void LJII() {
        final Aweme aweme;
        final String strLIZIZ;
        long jLongValue;
        String uid;
        C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
        InterfaceC2264181Dcz recordAbility = c19512111Fk.getRecordAbility();
        WeakReference<Aweme> weakReference = this.LIZIZ;
        if (weakReference == null || (aweme = weakReference.get()) == null || !LIZ(aweme) || (strLIZIZ = LIZIZ(aweme)) == null) {
            return;
        }
        int iLIZJ = c19512111Fk.getRecordAbility().LIZJ(strLIZIZ);
        boolean zAreEqual = Intrinsics.areEqual(recordAbility.LIZIZ(strLIZIZ), ProfileManager.VERSION);
        if (iLIZJ >= LIZJ(aweme) && !zAreEqual) {
            final InterfaceC2264181Dcz recordAbility2 = c19512111Fk.getRecordAbility();
            BottomToolBar bottomToolBarLIZ = C2264171Dcy.LIZ(aweme, this.LIZ);
            if (bottomToolBarLIZ != null) {
                String source = bottomToolBarLIZ.getSource();
                String str = "";
                if (source == null) {
                    source = "";
                }
                Long id = bottomToolBarLIZ.getId();
                if (id != null) {
                    jLongValue = id.longValue();
                } else {
                    jLongValue = 0;
                }
                String disableExtra = bottomToolBarLIZ.getDisableExtra();
                String fromUserId = aweme.getFromUserId();
                if (fromUserId == null) {
                    fromUserId = "";
                }
                User author = aweme.getAuthor();
                if (author == null || (uid = author.getUid()) == null) {
                    uid = "";
                }
                String aid = aweme.getAid();
                if (aid != null) {
                    str = aid;
                }
                recordAbility2.LJ(new C0GAW(jLongValue, source, "bottom_toolbar", "show", disableExtra, fromUserId, uid, str), new C0GAV() { // from class: X.1Dcr
                    @Override // X.C0GAV
                    public final void onResult(boolean z) {
                        if (!z) {
                            return;
                        }
                        String strLIZIZ2 = this.LIZIZ(aweme);
                        if (strLIZIZ2 != null) {
                            try {
                                PostReachModuleManager.LJ.add(strLIZIZ2);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid28.pos3", "atexi4se", "java/lang/Exception", ProfileManager.VERSION);
                                PostReachModuleManager.LJ.clear();
                                ALog.e("PostReachModuleManager", "addToShownMap exception: itemKey=".concat(strLIZIZ2), e);
                            }
                        }
                        this.LIZIZ = null;
                        recordAbility2.LIZLLL(strLIZIZ);
                        String aid2 = aweme.getAid();
                        if (aid2 != null) {
                            EventBusWrapper.post(new C19895612m7(aid2, false));
                        }
                    }
                });
            }
        }
    }

    public PostReachModuleManager(InterfaceC550250LbI managerContext) {
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        this.LIZ = managerContext;
    }

    public final boolean LIZLLL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        BottomToolBar bottomToolBarLIZ = C2264171Dcy.LIZ(aweme, this.LIZ);
        if (bottomToolBarLIZ != null && bottomToolBarLIZ.isBottomBarUiSwitch()) {
            return true;
        }
        return false;
    }

    public final boolean LIZ(Aweme aweme) {
        BottomToolBar bottomToolBarLIZ = C2264171Dcy.LIZ(aweme, this.LIZ);
        if (bottomToolBarLIZ == null || bottomToolBarLIZ.getBanBackupAndExit() == 1) {
            return false;
        }
        if (C0G0D.LJI(Integer.valueOf(bottomToolBarLIZ.getBottomBarShowNumThreshold())) <= 0 && bottomToolBarLIZ.getResidentType() != 0) {
            return false;
        }
        return true;
    }

    public final int LIZJ(Aweme aweme) {
        Integer numValueOf;
        BottomToolBar bottomToolBarLIZ = C2264171Dcy.LIZ(aweme, this.LIZ);
        if (bottomToolBarLIZ != null) {
            numValueOf = Integer.valueOf(bottomToolBarLIZ.getBottomBarShowNumThreshold());
        } else {
            numValueOf = null;
        }
        int iLJI = C0G0D.LJI(numValueOf);
        if (iLJI > 0) {
            return RangesKt___RangesKt.coerceAtMost(C083300Cu.LIZ, iLJI);
        }
        return C083300Cu.LIZ;
    }

    public final String LIZIZ(Aweme aweme) {
        BottomToolBar bottomToolBarLIZ;
        String aid = aweme.getAid();
        if (aid == null || (bottomToolBarLIZ = C2264171Dcy.LIZ(aweme, this.LIZ)) == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Bottom_");
        sb.append(aid);
        sb.append('_');
        sb.append(bottomToolBarLIZ.getSource());
        sb.append('_');
        sb.append(bottomToolBarLIZ.getId());
        sb.append('_');
        sb.append(bottomToolBarLIZ.getUniqueId());
        return StringBuilderCache.release(sb);
    }

    public final void LJI(Aweme aweme, ItemStatus itemStatus) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(itemStatus, "itemStatus");
        if (!LIZ(aweme)) {
            return;
        }
        InterfaceC2264181Dcz recordAbility = C19512111Fk.LIZIZ.getRecordAbility();
        String strLIZIZ = LIZIZ(aweme);
        if (strLIZIZ != null && !Intrinsics.areEqual(recordAbility.LIZIZ(strLIZIZ), ProfileManager.VERSION)) {
            if (itemStatus == ItemStatus.SHOW) {
                recordAbility.LIZ(strLIZIZ);
            } else {
                if (itemStatus != ItemStatus.CLICK) {
                    return;
                }
                recordAbility.LJFF(strLIZIZ);
            }
        }
    }

    public final void LJFF(FragmentActivity fragmentActivity, long j, Aweme aweme, FeedParam feedParam) throws JSONException {
        FragmentManager supportFragmentManager;
        String tabDesc;
        String bizData;
        String bizLogExtra;
        int showingCoverTopLeftCorner;
        VideoAnalyzeContainerBottomFragment videoAnalyzeContainerBottomFragment;
        String scheme;
        UrlModel optimizedCover;
        Video video;
        UrlModel cover;
        List<String> urlList;
        String str;
        Long lValueOf;
        Video video2;
        UrlModel optimizedCover2;
        List<String> urlList2;
        Integer numValueOf;
        if (fragmentActivity == null || (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) == null || aweme == null) {
            return;
        }
        BottomToolBar bottomToolBarLIZ = C2264171Dcy.LIZ(aweme, this.LIZ);
        C2264291DdA c2264291DdA = VideoAnalyzeContainerBottomFragment.Companion;
        InterfaceC550250LbI managerContext = this.LIZ;
        Integer numValueOf2 = null;
        if (bottomToolBarLIZ != null) {
            tabDesc = bottomToolBarLIZ.getTabDesc();
        } else {
            tabDesc = null;
        }
        BottomToolBar bottomToolBarLIZ2 = C2264171Dcy.LIZ(aweme, this.LIZ);
        String string = "";
        if (bottomToolBarLIZ2 != null && (scheme = bottomToolBarLIZ2.getScheme()) != null) {
            StringBuilder sb = new StringBuilder(scheme);
            JSONObject jSONObject = new JSONObject();
            try {
                JSONObject jSONObjectPut = jSONObject.put("aid", aweme.getAid());
                if (!C21629519e6.LJJJIL(aweme)) {
                    jSONObjectPut.put("type", 1);
                    jSONObjectPut.put("total_video_duration", aweme.duration);
                } else {
                    jSONObjectPut.put("type", 2);
                    List<ImageUrlStruct> list = aweme.images;
                    if (list != null) {
                        numValueOf = Integer.valueOf(list.size());
                    } else {
                        numValueOf = null;
                    }
                    jSONObjectPut.put("total_photos", numValueOf);
                }
                Video video3 = aweme.getVideo();
                if (video3 != null) {
                    optimizedCover = video3.getOptimizedCover();
                } else {
                    optimizedCover = null;
                }
                if (!C996940bwP.LIZ(optimizedCover) ? !((video = aweme.getVideo()) == null || (cover = video.getCover()) == null || (urlList = cover.getUrlList()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) == null) : !((video2 = aweme.getVideo()) == null || (optimizedCover2 = video2.getOptimizedCover()) == null || (urlList2 = optimizedCover2.getUrlList()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList2)) == null)) {
                    string = str;
                }
                jSONObjectPut.put("cover_url", string);
                JSONObject jSONObjectPut2 = jSONObjectPut.put("log_extra", new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("authority_status", C2255491D9s.LIZ(aweme)))));
                AwemeStatistics statistics = aweme.getStatistics();
                if (statistics != null) {
                    lValueOf = Long.valueOf(statistics.getPlayCount());
                } else {
                    lValueOf = null;
                }
                jSONObjectPut2.put("vv_info", new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("vv_count", lValueOf))));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("&initial_data=");
                sb2.append(URLEncoder.encode(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "UTF-8"));
                sb.append(StringBuilderCache.release(sb2));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid28.pos3", "gdiasc", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
            string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        if (bottomToolBarLIZ != null) {
            bizData = bottomToolBarLIZ.getBizData();
            bizLogExtra = bottomToolBarLIZ.getBizLogExtra();
        } else {
            bizData = null;
            bizLogExtra = null;
        }
        if (feedParam != null) {
            showingCoverTopLeftCorner = feedParam.getShowingCoverTopLeftCorner();
        } else {
            showingCoverTopLeftCorner = -1;
        }
        Integer numValueOf3 = Integer.valueOf(showingCoverTopLeftCorner);
        CreatorDiagnoseSturct creatorDiagnoseSturct = aweme.creatorDiagnose;
        if (creatorDiagnoseSturct != null) {
            numValueOf2 = Integer.valueOf(creatorDiagnoseSturct.getDiagnoseType());
        }
        VideoAnalyzePopupData videoAnalyzePopupData = new VideoAnalyzePopupData("from_only_diagnose", j, tabDesc, string, bizData, bizLogExtra, numValueOf3, numValueOf2);
        c2264291DdA.getClass();
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("VideoAnalyzeContainerBottomFragment");
        if (!(fragmentFindFragmentByTag instanceof VideoAnalyzeContainerBottomFragment) || (videoAnalyzeContainerBottomFragment = (VideoAnalyzeContainerBottomFragment) fragmentFindFragmentByTag) == null) {
            videoAnalyzeContainerBottomFragment = new VideoAnalyzeContainerBottomFragment();
        }
        Bundle bundle = new Bundle();
        bundle.putSerializable("PopupData", videoAnalyzePopupData);
        videoAnalyzeContainerBottomFragment.setArguments(bundle);
        if (!videoAnalyzeContainerBottomFragment.isAdded()) {
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(videoAnalyzeContainerBottomFragment, "VideoAnalyzeContainerBottomFragment");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        videoAnalyzeContainerBottomFragment.setManagerContext(managerContext);
    }

    public final void LJ(Aweme aweme, String enterFrom, String type, String isOverdue, String position) {
        String str;
        String bizLogExtra;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(isOverdue, "isOverdue");
        Intrinsics.checkNotNullParameter(position, "position");
        if (aweme != null) {
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            boolean zIsStory = aweme.isStory();
            String strLIZ = C2255491D9s.LIZ(aweme);
            if (this.LIZJ) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            String str2 = this.LIZLLL;
            if (str2 == null) {
                str2 = "";
            }
            BottomToolBar bottomToolBarLIZ = C2264171Dcy.LIZ(aweme, this.LIZ);
            if (bottomToolBarLIZ == null || (bizLogExtra = bottomToolBarLIZ.getBizLogExtra()) == null) {
                bizLogExtra = "";
            }
            C2264081Dcp.LIZ(new C2264131Dcu(zIsStory ? 1 : 0, aid, enterFrom, type, isOverdue, strLIZ, position, str, str2, bizLogExtra));
        }
    }
}
