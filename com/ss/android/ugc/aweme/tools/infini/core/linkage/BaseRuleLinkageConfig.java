package com.ss.android.ugc.aweme.tools.infini.core.linkage;

import X.C712020Rpd;
import X.C724820SOn;
import X.C724850SOq;
import X.C724860SOr;
import X.C724880SOt;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentTransition;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public abstract class BaseRuleLinkageConfig extends AbsNLETrackSlotLinkageConfig {
    public final String a = getClass().getSimpleName();

    public abstract void LJFF(String str);

    public abstract void LJI(int i, int i2, String str);

    public abstract Set<NLETrackSlot> LJIIIIZZ(NLEModel nLEModel);

    public abstract int LJIIIZ();

    @Override // com.ss.android.ugc.aweme.tools.infini.core.linkage.AbsNLETrackSlotLinkageConfig
    public final Set<NLETrackSlot> LJ(NLETrack leader, NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(leader, "leader");
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        Set<NLETrackSlot> setLJIIIIZZ = LJIIIIZZ(nleModel);
        ArrayList arrayList = new ArrayList();
        for (Object obj : setLJIIIIZZ) {
            if (LJII(nleModel, (NLETrackSlot) obj)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.toSet(arrayList);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.linkage.AbsNLETrackSlotLinkageConfig
    public final Set LIZLLL(NLEModel nleModel, NLETrackSlot leader) {
        long jLIZLLL;
        Intrinsics.checkNotNullParameter(leader, "leader");
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        Set<NLETrackSlot> setLJIIIIZZ = LJIIIIZZ(nleModel);
        ArrayList arrayList = new ArrayList();
        for (Object obj : setLJIIIIZZ) {
            NLETrackSlot nLETrackSlot = (NLETrackSlot) obj;
            if (!LJII(nleModel, nLETrackSlot)) {
                long jLJ = nLETrackSlot.LJ();
                long jLJ2 = leader.LJ();
                NLESegmentTransition nLESegmentTransitionLJJJLL = leader.LJJJLL();
                if (nLESegmentTransitionLJJJLL != null && nLESegmentTransitionLJJJLL.LIZJ()) {
                    jLIZLLL = leader.LIZLLL() - (nLESegmentTransitionLJJJLL.LIZLLL() / 2);
                } else {
                    jLIZLLL = leader.LIZLLL();
                }
                if (jLJ2 <= jLJ && jLJ < jLIZLLL) {
                    arrayList.add(obj);
                }
            }
        }
        return CollectionsKt___CollectionsKt.toSet(arrayList);
    }

    public final boolean LJII(NLEModel nLEModel, NLETrackSlot nLETrackSlot) {
        if (C724850SOq.LIZ(nLETrackSlot.LJ()) == C724850SOq.LIZ(nLEModel.LJJJLL().LJ()) || nLETrackSlot.LJIIJJI() == -2) {
            if (C724850SOq.LIZ(nLETrackSlot.LIZLLL()) == C724850SOq.LIZ(nLEModel.LJJJLL().LIZLLL()) || nLETrackSlot.LIZIZ() == -2) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.linkage.AbsNLETrackSlotLinkageConfig
    public final void LIZIZ(NLETrack leaderBeforeChange, NLETrack leaderAfterChange, Set<? extends NLETrackSlot> followersBeforeChange, NLEModel nleModelBeforeChange) {
        Intrinsics.checkNotNullParameter(leaderBeforeChange, "leaderBeforeChange");
        Intrinsics.checkNotNullParameter(leaderAfterChange, "leaderAfterChange");
        Intrinsics.checkNotNullParameter(followersBeforeChange, "followersBeforeChange");
        Intrinsics.checkNotNullParameter(nleModelBeforeChange, "nleModelBeforeChange");
        for (NLENode nLENode : followersBeforeChange) {
            C724880SOt c724880SOt = C724880SOt.LIZIZ;
            String clazz = this.a;
            Intrinsics.checkNotNullExpressionValue(clazz, "clazz");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("----------------- leader ");
            sb.append(leaderBeforeChange.getUUID());
            sb.append(" follower ");
            sb.append(nLENode.getUUID());
            sb.append(" 轨道联动逻辑开始------------------------");
            ToolsLogUtil.d(c724880SOt, clazz, StringBuilderCache.release(sb));
            ArrayList<NLETrackSlot> arrayListLJJLIIJ = leaderAfterChange.LJJLIIJ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
            long jLJ = ((NLETimeSpaceNode) CollectionsKt___CollectionsKt.first((List) arrayListLJJLIIJ)).LJ();
            ArrayList<NLETrackSlot> arrayListLJJLIIJ2 = leaderAfterChange.LJJLIIJ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ2, "getSortedSlots(...)");
            long jLIZLLL = ((NLETimeSpaceNode) CollectionsKt___CollectionsKt.last((List) arrayListLJJLIIJ2)).LIZLLL();
            String uuid = nLENode.getUUID();
            Intrinsics.checkNotNullExpressionValue(uuid, "getUUID(...)");
            LJI(C724850SOq.LIZ(jLJ), C724850SOq.LIZ(jLIZLLL), uuid);
            String clazz2 = this.a;
            Intrinsics.checkNotNullExpressionValue(clazz2, "clazz");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("leader ");
            sb2.append(leaderBeforeChange.getUUID());
            sb2.append(" 的 follower ");
            sb2.append(nLENode.getUUID());
            sb2.append(" 跟随整个轨道的长度\nStartTime -> ");
            sb2.append(jLJ);
            sb2.append(", EndTime -> ");
            sb2.append(jLIZLLL);
            sb2.append(' ');
            ToolsLogUtil.d(c724880SOt, clazz2, StringBuilderCache.release(sb2));
            String clazz3 = this.a;
            Intrinsics.checkNotNullExpressionValue(clazz3, "clazz");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("----------------- leader ");
            sb3.append(leaderBeforeChange.getUUID());
            sb3.append(" follower ");
            sb3.append(nLENode.getUUID());
            sb3.append(" 轨道联动逻辑结束------------------------");
            ToolsLogUtil.d(c724880SOt, clazz3, StringBuilderCache.release(sb3));
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.linkage.AbsNLETrackSlotLinkageConfig
    public final void LIZJ(NLETrackSlot leaderBeforeChange, NLETrackSlot leaderAfterChange, Set<? extends NLETrackSlot> followersBeforeChange, NLEModel nleModelBeforeChange, NLELinkageChangeType leaderChangeType, String actionType) {
        long timeClipEnd;
        long timeClipStart;
        Intrinsics.checkNotNullParameter(leaderBeforeChange, "leaderBeforeChange");
        Intrinsics.checkNotNullParameter(leaderAfterChange, "leaderAfterChange");
        Intrinsics.checkNotNullParameter(followersBeforeChange, "followersBeforeChange");
        Intrinsics.checkNotNullParameter(nleModelBeforeChange, "nleModelBeforeChange");
        Intrinsics.checkNotNullParameter(leaderChangeType, "leaderChangeType");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        for (NLETimeSpaceNode nLETimeSpaceNode : followersBeforeChange) {
            C724880SOt c724880SOt = C724880SOt.LIZIZ;
            String clazz = this.a;
            Intrinsics.checkNotNullExpressionValue(clazz, "clazz");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("----------------- leader ");
            sb.append(leaderBeforeChange.getUUID());
            sb.append(" follower ");
            sb.append(nLETimeSpaceNode.getUUID());
            sb.append(" 轨道联动逻辑开始------------------------");
            ToolsLogUtil.d(c724880SOt, clazz, StringBuilderCache.release(sb));
            int i = C724820SOn.LIZ[leaderChangeType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    String clazz2 = this.a;
                    Intrinsics.checkNotNullExpressionValue(clazz2, "clazz");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("监测到 leader ");
                    sb2.append(leaderBeforeChange.getUUID());
                    sb2.append(" 发生删除 ");
                    ToolsLogUtil.d(c724880SOt, clazz2, StringBuilderCache.release(sb2));
                    String uuid = nLETimeSpaceNode.getUUID();
                    Intrinsics.checkNotNullExpressionValue(uuid, "getUUID(...)");
                    LJFF(uuid);
                    String clazz3 = this.a;
                    Intrinsics.checkNotNullExpressionValue(clazz3, "clazz");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("leader ");
                    sb3.append(leaderBeforeChange.getUUID());
                    sb3.append(" 的 follower ");
                    sb3.append(nLETimeSpaceNode.getUUID());
                    sb3.append(" 因 leader 删除而被删除 ");
                    ToolsLogUtil.d(c724880SOt, clazz3, StringBuilderCache.release(sb3));
                }
            } else {
                NLESegmentVideo nLESegmentVideoLIZ = C712020Rpd.LIZ(leaderBeforeChange);
                NLESegmentVideo nLESegmentVideoLIZ2 = C712020Rpd.LIZ(leaderAfterChange);
                long jLJ = nLETimeSpaceNode.LJ() - leaderBeforeChange.LJ();
                long jLIZLLL = nLETimeSpaceNode.LIZLLL() - leaderBeforeChange.LIZLLL();
                String clazz4 = this.a;
                Intrinsics.checkNotNullExpressionValue(clazz4, "clazz");
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("leader ");
                sb4.append(leaderBeforeChange.getUUID());
                sb4.append(" 的 follower ");
                sb4.append(nLETimeSpaceNode.getUUID());
                sb4.append(" 头尾距离 leader 头尾的量为\ntargetFollowerLeaderStartTimeDiff -> ");
                sb4.append(jLJ);
                sb4.append(", targetFollowerLeaderEndTimeDiff -> ");
                sb4.append(jLIZLLL);
                sb4.append(' ');
                ToolsLogUtil.d(c724880SOt, clazz4, StringBuilderCache.release(sb4));
                if (nLESegmentVideoLIZ != null && nLESegmentVideoLIZ2 != null) {
                    float speed = nLESegmentVideoLIZ2.getSpeed() / nLESegmentVideoLIZ.getSpeed();
                    if (speed != 1.0f) {
                        String clazz5 = this.a;
                        Intrinsics.checkNotNullExpressionValue(clazz5, "clazz");
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("监测到 leader ");
                        sb5.append(leaderBeforeChange.getUUID());
                        sb5.append(" 发生变速 speedChange: ");
                        sb5.append(speed);
                        sb5.append(' ');
                        ToolsLogUtil.d(c724880SOt, clazz5, StringBuilderCache.release(sb5));
                        jLJ = (long) (jLJ / speed);
                        jLIZLLL = (long) (jLIZLLL / speed);
                        String clazz6 = this.a;
                        Intrinsics.checkNotNullExpressionValue(clazz6, "clazz");
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("leader ");
                        sb6.append(leaderBeforeChange.getUUID());
                        sb6.append(" 的 follower ");
                        sb6.append(nLETimeSpaceNode.getUUID());
                        sb6.append(" 触发变速联动逻辑 头尾距离 leader 头尾的量为\ntargetFollowerLeaderStartTimeDiff -> ");
                        sb6.append(jLJ);
                        sb6.append(", targetFollowerLeaderEndTimeDiff -> ");
                        sb6.append(jLIZLLL);
                        sb6.append(' ');
                        ToolsLogUtil.d(c724880SOt, clazz6, StringBuilderCache.release(sb6));
                    }
                    timeClipStart = (long) ((nLESegmentVideoLIZ2.getTimeClipStart() - nLESegmentVideoLIZ.getTimeClipStart()) / speed);
                    timeClipEnd = (long) ((nLESegmentVideoLIZ2.getTimeClipEnd() - nLESegmentVideoLIZ.getTimeClipEnd()) / speed);
                } else {
                    timeClipEnd = 0;
                    timeClipStart = 0;
                }
                if (timeClipStart != 0) {
                    String clazz7 = this.a;
                    Intrinsics.checkNotNullExpressionValue(clazz7, "clazz");
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("监测到 leader ");
                    sb7.append(leaderBeforeChange.getUUID());
                    sb7.append(" 发生头部裁剪 timeClipStartDiff: ");
                    sb7.append(timeClipStart);
                    ToolsLogUtil.d(c724880SOt, clazz7, StringBuilderCache.release(sb7));
                    if (timeClipStart > 0) {
                        if (timeClipStart > jLJ) {
                            String clazz8 = this.a;
                            Intrinsics.checkNotNullExpressionValue(clazz8, "clazz");
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append("leader ");
                            sb8.append(leaderBeforeChange.getUUID());
                            sb8.append(" 的 follower ");
                            sb8.append(nLETimeSpaceNode.getUUID());
                            sb8.append(" 触发头部裁剪联动逻辑，正向裁剪量大于 targetFollowerLeaderStartTimeDiff, follower 开头对齐 leader 的开头, 头尾距离 leader 头尾的量为\ntargetFollowerLeaderStartTimeDiff -> ");
                            sb8.append(0L);
                            sb8.append(", targetFollowerLeaderEndTimeDiff -> ");
                            sb8.append(jLIZLLL);
                            sb8.append(' ');
                            ToolsLogUtil.d(c724880SOt, clazz8, StringBuilderCache.release(sb8));
                            jLJ = 0;
                        } else {
                            jLJ -= timeClipStart;
                            String clazz9 = this.a;
                            Intrinsics.checkNotNullExpressionValue(clazz9, "clazz");
                            StringBuilder sb9 = StringBuilderCache.get();
                            sb9.append("leader ");
                            sb9.append(leaderBeforeChange.getUUID());
                            sb9.append(" 的 follower ");
                            sb9.append(nLETimeSpaceNode.getUUID());
                            sb9.append(" 触发头部裁剪联动逻辑，正向裁剪量小于 targetFollowerLeaderStartTimeDiff, 头尾距离 leader 头尾的量为\ntargetFollowerLeaderStartTimeDiff -> ");
                            sb9.append(jLJ);
                            sb9.append(", targetFollowerLeaderEndTimeDiff -> ");
                            sb9.append(jLIZLLL);
                            sb9.append(' ');
                            ToolsLogUtil.d(c724880SOt, clazz9, StringBuilderCache.release(sb9));
                        }
                    } else {
                        jLJ -= timeClipStart;
                        String clazz10 = this.a;
                        Intrinsics.checkNotNullExpressionValue(clazz10, "clazz");
                        StringBuilder sb10 = StringBuilderCache.get();
                        sb10.append("leader ");
                        sb10.append(leaderBeforeChange.getUUID());
                        sb10.append(" 的 follower ");
                        sb10.append(nLETimeSpaceNode.getUUID());
                        sb10.append(" 触发适配头部裁剪的联动逻辑, targetFollowerLeaderStartTimeDiff -> ");
                        sb10.append(jLJ);
                        sb10.append(", targetFollowerLeaderEndTimeDiff -> ");
                        sb10.append(jLIZLLL);
                        sb10.append(' ');
                        ToolsLogUtil.d(c724880SOt, clazz10, StringBuilderCache.release(sb10));
                    }
                }
                if (timeClipEnd != 0) {
                    String clazz11 = this.a;
                    Intrinsics.checkNotNullExpressionValue(clazz11, "clazz");
                    StringBuilder sb11 = StringBuilderCache.get();
                    sb11.append("监测到 leader ");
                    sb11.append(leaderBeforeChange.getUUID());
                    sb11.append(" 发生尾部裁剪 timeClipEndDiff: ");
                    sb11.append(timeClipEnd);
                    sb11.append(' ');
                    ToolsLogUtil.d(c724880SOt, clazz11, StringBuilderCache.release(sb11));
                    if (timeClipEnd > 0) {
                        jLIZLLL -= timeClipEnd;
                        String clazz12 = this.a;
                        Intrinsics.checkNotNullExpressionValue(clazz12, "clazz");
                        StringBuilder sb12 = StringBuilderCache.get();
                        sb12.append("leader ");
                        sb12.append(leaderBeforeChange.getUUID());
                        sb12.append(" 的 follower ");
                        sb12.append(nLETimeSpaceNode.getUUID());
                        sb12.append(" 触发适配尾部裁剪的联动逻辑, targetFollowerLeaderStartTimeDiff -> ");
                        sb12.append(jLJ);
                        sb12.append(", targetFollowerLeaderEndTimeDiff -> ");
                        sb12.append(jLIZLLL);
                        sb12.append(' ');
                        ToolsLogUtil.d(c724880SOt, clazz12, StringBuilderCache.release(sb12));
                    } else if (jLIZLLL > 0) {
                        String clazz13 = this.a;
                        Intrinsics.checkNotNullExpressionValue(clazz13, "clazz");
                        StringBuilder sb13 = StringBuilderCache.get();
                        sb13.append("leader ");
                        sb13.append(leaderBeforeChange.getUUID());
                        sb13.append(" 的 follower ");
                        sb13.append(nLETimeSpaceNode.getUUID());
                        sb13.append(" 触发适配尾部裁剪的联动逻辑, follower 尾部是超出 leader 保持原本尾部距离\ntargetFollowerLeaderStartTimeDiff -> ");
                        sb13.append(jLJ);
                        sb13.append(", targetFollowerLeaderEndTimeDiff -> ");
                        sb13.append(jLIZLLL);
                        sb13.append(' ');
                        ToolsLogUtil.d(c724880SOt, clazz13, StringBuilderCache.release(sb13));
                    } else if (jLIZLLL < 0) {
                        if (jLIZLLL < timeClipEnd) {
                            jLIZLLL -= timeClipEnd;
                            String clazz14 = this.a;
                            Intrinsics.checkNotNullExpressionValue(clazz14, "clazz");
                            StringBuilder sb14 = StringBuilderCache.get();
                            sb14.append("leader ");
                            sb14.append(leaderBeforeChange.getUUID());
                            sb14.append(" 的 follower ");
                            sb14.append(nLETimeSpaceNode.getUUID());
                            sb14.append(" 触发适配尾部裁剪的联动逻辑, 负向裁剪的量小于 follower 尾部到 leader 尾部的距离，那么距离直接缩减\ntargetFollowerLeaderStartTimeDiff -> ");
                            sb14.append(jLJ);
                            sb14.append(", targetFollowerLeaderEndTimeDiff -> ");
                            sb14.append(jLIZLLL);
                            sb14.append(' ');
                            ToolsLogUtil.d(c724880SOt, clazz14, StringBuilderCache.release(sb14));
                        } else {
                            String clazz15 = this.a;
                            Intrinsics.checkNotNullExpressionValue(clazz15, "clazz");
                            StringBuilder sb15 = StringBuilderCache.get();
                            sb15.append("leader ");
                            sb15.append(leaderBeforeChange.getUUID());
                            sb15.append(" 的 follower ");
                            sb15.append(nLETimeSpaceNode.getUUID());
                            sb15.append(" 触发适配尾部裁剪的联动逻辑, 负向裁剪的量大于 follower 尾部到 leader 尾部的距离，那么距离直接变为 0\ntargetFollowerLeaderStartTimeDiff -> ");
                            sb15.append(jLJ);
                            sb15.append(", targetFollowerLeaderEndTimeDiff -> ");
                            sb15.append(0L);
                            sb15.append(' ');
                            ToolsLogUtil.d(c724880SOt, clazz15, StringBuilderCache.release(sb15));
                            jLIZLLL = 0;
                        }
                    } else {
                        String clazz16 = this.a;
                        Intrinsics.checkNotNullExpressionValue(clazz16, "clazz");
                        StringBuilder sb16 = StringBuilderCache.get();
                        sb16.append("leader ");
                        sb16.append(leaderBeforeChange.getUUID());
                        sb16.append(" 的 follower ");
                        sb16.append(nLETimeSpaceNode.getUUID());
                        sb16.append(" 触发适配尾部裁剪的联动逻辑, follower 尾部是对齐 leader 的情况 , 继续保持 0\ntargetFollowerLeaderStartTimeDiff -> ");
                        sb16.append(jLJ);
                        sb16.append(", targetFollowerLeaderEndTimeDiff -> ");
                        sb16.append(0L);
                        sb16.append(' ');
                        ToolsLogUtil.d(c724880SOt, clazz16, StringBuilderCache.release(sb16));
                        jLIZLLL = 0;
                    }
                }
                if (jLJ > leaderAfterChange.getDuration()) {
                    jLJ = leaderAfterChange.getDuration();
                }
                long jLJIIJJI = leaderAfterChange.LJIIJJI() + jLJ;
                long jLIZIZ = leaderAfterChange.LIZIZ() + jLIZLLL;
                if (jLIZIZ - jLJIIJJI < TimeUnit.MILLISECONDS.toMicros(100L)) {
                    String uuid2 = nLETimeSpaceNode.getUUID();
                    Intrinsics.checkNotNullExpressionValue(uuid2, "getUUID(...)");
                    LJFF(uuid2);
                    String clazz17 = this.a;
                    Intrinsics.checkNotNullExpressionValue(clazz17, "clazz");
                    StringBuilder sb17 = StringBuilderCache.get();
                    sb17.append("leader ");
                    sb17.append(leaderBeforeChange.getUUID());
                    sb17.append(" 的 follower ");
                    sb17.append(nLETimeSpaceNode.getUUID());
                    sb17.append(" 因时长过短被删除 ");
                    ToolsLogUtil.d(c724880SOt, clazz17, StringBuilderCache.release(sb17));
                } else {
                    long jLIZIZ2 = C724860SOr.LIZIZ(LJIIIZ());
                    long jMin = Math.min(jLIZIZ, jLIZIZ2);
                    if (jMin > jLIZIZ2) {
                        String clazz18 = this.a;
                        Intrinsics.checkNotNullExpressionValue(clazz18, "clazz");
                        StringBuilder sb18 = StringBuilderCache.get();
                        sb18.append("leader ");
                        sb18.append(leaderBeforeChange.getUUID());
                        sb18.append(" 的 follower ");
                        sb18.append(nLETimeSpaceNode.getUUID());
                        sb18.append(" 因超过总素材时长被裁剪\nStartTime -> ");
                        sb18.append(jLJIIJJI);
                        sb18.append(", EndTime -> ");
                        sb18.append(jMin);
                        sb18.append(' ');
                        ToolsLogUtil.d(c724880SOt, clazz18, StringBuilderCache.release(sb18));
                    }
                    String uuid3 = nLETimeSpaceNode.getUUID();
                    Intrinsics.checkNotNullExpressionValue(uuid3, "getUUID(...)");
                    LJI(C724850SOq.LIZ(jLJIIJJI), C724850SOq.LIZ(jMin), uuid3);
                    String clazz19 = this.a;
                    Intrinsics.checkNotNullExpressionValue(clazz19, "clazz");
                    StringBuilder sb19 = StringBuilderCache.get();
                    sb19.append("leader ");
                    sb19.append(leaderBeforeChange.getUUID());
                    sb19.append(" 的 follower ");
                    sb19.append(nLETimeSpaceNode.getUUID());
                    sb19.append(" 最终时长为\nStartTime -> ");
                    sb19.append(jLJIIJJI);
                    sb19.append(", EndTime -> ");
                    sb19.append(jMin);
                    sb19.append(' ');
                    ToolsLogUtil.d(c724880SOt, clazz19, StringBuilderCache.release(sb19));
                }
            }
            String clazz20 = this.a;
            Intrinsics.checkNotNullExpressionValue(clazz20, "clazz");
            StringBuilder sb20 = StringBuilderCache.get();
            sb20.append("----------------- leader ");
            sb20.append(leaderBeforeChange.getUUID());
            sb20.append(" follower ");
            sb20.append(nLETimeSpaceNode.getUUID());
            sb20.append(" 轨道联动逻辑结束------------------------");
            ToolsLogUtil.d(c724880SOt, clazz20, StringBuilderCache.release(sb20));
        }
    }
}
