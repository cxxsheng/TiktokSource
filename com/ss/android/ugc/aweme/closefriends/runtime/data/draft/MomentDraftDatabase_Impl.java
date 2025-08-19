package com.ss.android.ugc.aweme.closefriends.runtime.data.draft;

import X.C1773460w8r;
import X.InterfaceC1773250w8W;
import android.database.Cursor;
import androidx.room.DatabaseConfiguration;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.runtime.data.draft.MomentDraft;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes30.dex */
public final class MomentDraftDatabase_Impl extends MomentDraftDatabase {
    public volatile C1773460w8r LIZ;

    @Override // androidx.room.RoomDatabase
    public final Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    public final Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(InterfaceC1773250w8W.class, Collections.emptyList());
        return map;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0w8r] */
    @Override // com.ss.android.ugc.aweme.closefriends.runtime.data.draft.MomentDraftDatabase
    public final InterfaceC1773250w8W LIZJ() {
        C1773460w8r c1773460w8r;
        if (this.LIZ != null) {
            return this.LIZ;
        }
        synchronized (this) {
            if (this.LIZ == null) {
                this.LIZ = new InterfaceC1773250w8W(this) { // from class: X.0w8r
                    public final RoomDatabase LIZ;
                    public final C1773430w8o LIZIZ;
                    public final C1773470w8s LIZJ;
                    public final C1773440w8p LIZLLL;

                    @Override // X.InterfaceC1773250w8W
                    public final List<MomentDraft> LIZLLL() throws Throwable {
                        String string;
                        String string2;
                        String string3;
                        String string4;
                        String string5;
                        Integer numValueOf;
                        Integer numValueOf2;
                        boolean z;
                        String string6;
                        String string7;
                        String string8;
                        String string9;
                        String string10;
                        String string11;
                        String string12;
                        boolean z2;
                        String string13;
                        boolean z3;
                        String string14;
                        String string15;
                        boolean z4;
                        String string16;
                        boolean z5;
                        Integer numValueOf3;
                        Boolean boolValueOf;
                        String string17;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM moment_draft", 0);
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "publish_id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "create_time");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "update_time");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "type");
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "file_path");
                            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "file_path_secondary");
                            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "video_type");
                            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "video_type_secondary");
                            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cover_file_path");
                            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cover_file_path_secondary");
                            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "camera_facing");
                            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "canvas_width");
                            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "canvas_height");
                            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "is_published");
                            try {
                                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "content_source");
                                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "permission_type");
                                int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "part_see_user_list");
                                int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "painted");
                                int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "text_added");
                                int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "extra_upload_text");
                                int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "activity_video_type");
                                int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "activity_extra_json");
                                int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "extra_upload_frames");
                                int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "retake_count");
                                int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "beautify_id");
                                int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "zoom");
                                int columnIndexOrThrow27 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "enable_flash");
                                int columnIndexOrThrow28 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "publish_extra_json");
                                int columnIndexOrThrow29 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "real_dual_camera");
                                int columnIndexOrThrow30 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "filter_list");
                                int columnIndexOrThrow31 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "filter_extra_json");
                                int columnIndexOrThrow32 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "is_new_moment_spring");
                                int columnIndexOrThrow33 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "notes_moment_text");
                                int columnIndexOrThrow34 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "is_moment_calendar_upload");
                                int columnIndexOrThrow35 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "is_calendar_recheck");
                                int columnIndexOrThrow36 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "publish_calendar_time");
                                int columnIndexOrThrow37 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "notes_audio_wave");
                                int columnIndexOrThrow38 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "video_duration");
                                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                                while (cursorQuery.moveToNext()) {
                                    MomentDraft momentDraft = new MomentDraft();
                                    if (cursorQuery.isNull(columnIndexOrThrow)) {
                                        string = null;
                                    } else {
                                        string = cursorQuery.getString(columnIndexOrThrow);
                                    }
                                    momentDraft.setPublishId(string);
                                    momentDraft.setCreateTime(cursorQuery.getLong(columnIndexOrThrow2));
                                    momentDraft.setUpdateTime(cursorQuery.getLong(columnIndexOrThrow3));
                                    momentDraft.setType(cursorQuery.getInt(columnIndexOrThrow4));
                                    if (cursorQuery.isNull(columnIndexOrThrow5)) {
                                        string2 = null;
                                    } else {
                                        string2 = cursorQuery.getString(columnIndexOrThrow5);
                                    }
                                    momentDraft.setFilePath(string2);
                                    if (cursorQuery.isNull(columnIndexOrThrow6)) {
                                        string3 = null;
                                    } else {
                                        string3 = cursorQuery.getString(columnIndexOrThrow6);
                                    }
                                    momentDraft.setFilePathSecondary(string3);
                                    momentDraft.setVideoType(cursorQuery.getInt(columnIndexOrThrow7));
                                    momentDraft.setVideoTypeSecondary(cursorQuery.getInt(columnIndexOrThrow8));
                                    if (cursorQuery.isNull(columnIndexOrThrow9)) {
                                        string4 = null;
                                    } else {
                                        string4 = cursorQuery.getString(columnIndexOrThrow9);
                                    }
                                    momentDraft.setCoverFilePath(string4);
                                    if (cursorQuery.isNull(columnIndexOrThrow10)) {
                                        string5 = null;
                                    } else {
                                        string5 = cursorQuery.getString(columnIndexOrThrow10);
                                    }
                                    momentDraft.setCoverFilePathSecondary(string5);
                                    momentDraft.setCameraFacing(cursorQuery.getInt(columnIndexOrThrow11));
                                    if (cursorQuery.isNull(columnIndexOrThrow12)) {
                                        numValueOf = null;
                                    } else {
                                        numValueOf = Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow12));
                                    }
                                    momentDraft.setCanvasWidth(numValueOf);
                                    if (cursorQuery.isNull(columnIndexOrThrow13)) {
                                        numValueOf2 = null;
                                    } else {
                                        numValueOf2 = Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow13));
                                    }
                                    momentDraft.setCanvasHeight(numValueOf2);
                                    boolean z6 = true;
                                    if (cursorQuery.getInt(columnIndexOrThrow14) != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    momentDraft.setPublished(z);
                                    if (cursorQuery.isNull(columnIndexOrThrow15)) {
                                        string6 = null;
                                    } else {
                                        string6 = cursorQuery.getString(columnIndexOrThrow15);
                                    }
                                    momentDraft.setSourceType(string6);
                                    momentDraft.setPermissionType(cursorQuery.getInt(columnIndexOrThrow16));
                                    if (cursorQuery.isNull(columnIndexOrThrow17)) {
                                        string7 = null;
                                    } else {
                                        string7 = cursorQuery.getString(columnIndexOrThrow17);
                                    }
                                    momentDraft.setPartSeeUserListJson(string7);
                                    momentDraft.setPainted(cursorQuery.getInt(columnIndexOrThrow18));
                                    momentDraft.setTextAdded(cursorQuery.getInt(columnIndexOrThrow19));
                                    if (cursorQuery.isNull(columnIndexOrThrow20)) {
                                        string8 = null;
                                    } else {
                                        string8 = cursorQuery.getString(columnIndexOrThrow20);
                                    }
                                    momentDraft.setExtraUploadText(string8);
                                    if (cursorQuery.isNull(columnIndexOrThrow21)) {
                                        string9 = null;
                                    } else {
                                        string9 = cursorQuery.getString(columnIndexOrThrow21);
                                    }
                                    momentDraft.setActivityVideoType(string9);
                                    if (cursorQuery.isNull(columnIndexOrThrow22)) {
                                        string10 = null;
                                    } else {
                                        string10 = cursorQuery.getString(columnIndexOrThrow22);
                                    }
                                    momentDraft.setActivityExtraJson(string10);
                                    if (cursorQuery.isNull(columnIndexOrThrow23)) {
                                        string11 = null;
                                    } else {
                                        string11 = cursorQuery.getString(columnIndexOrThrow23);
                                    }
                                    momentDraft.setExtraUploadFrames(string11);
                                    momentDraft.setRetakeCount(cursorQuery.getInt(columnIndexOrThrow24));
                                    if (cursorQuery.isNull(columnIndexOrThrow25)) {
                                        string12 = null;
                                    } else {
                                        string12 = cursorQuery.getString(columnIndexOrThrow25);
                                    }
                                    momentDraft.setBeautifyId(string12);
                                    momentDraft.setZoom(cursorQuery.getFloat(columnIndexOrThrow26));
                                    if (cursorQuery.getInt(columnIndexOrThrow27) != 0) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    momentDraft.setEnableFlash(z2);
                                    if (cursorQuery.isNull(columnIndexOrThrow28)) {
                                        string13 = null;
                                    } else {
                                        string13 = cursorQuery.getString(columnIndexOrThrow28);
                                    }
                                    momentDraft.setPublishExtraJson(string13);
                                    if (cursorQuery.getInt(columnIndexOrThrow29) != 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    momentDraft.setRealDualCamera(z3);
                                    if (cursorQuery.isNull(columnIndexOrThrow30)) {
                                        string14 = null;
                                    } else {
                                        string14 = cursorQuery.getString(columnIndexOrThrow30);
                                    }
                                    momentDraft.setFilterList(string14);
                                    if (cursorQuery.isNull(columnIndexOrThrow31)) {
                                        string15 = null;
                                    } else {
                                        string15 = cursorQuery.getString(columnIndexOrThrow31);
                                    }
                                    momentDraft.setFilterExtraJson(string15);
                                    if (cursorQuery.getInt(columnIndexOrThrow32) != 0) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    momentDraft.setNewMomentSpring(z4);
                                    if (cursorQuery.isNull(columnIndexOrThrow33)) {
                                        string16 = null;
                                    } else {
                                        string16 = cursorQuery.getString(columnIndexOrThrow33);
                                    }
                                    momentDraft.setNotesMomentText(string16);
                                    if (cursorQuery.getInt(columnIndexOrThrow34) != 0) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    momentDraft.setMomentCalendarUpload(z5);
                                    if (!cursorQuery.isNull(columnIndexOrThrow35)) {
                                        numValueOf3 = Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow35));
                                    } else {
                                        numValueOf3 = null;
                                    }
                                    if (numValueOf3 == null) {
                                        boolValueOf = null;
                                    } else {
                                        if (numValueOf3.intValue() == 0) {
                                            z6 = false;
                                        }
                                        boolValueOf = Boolean.valueOf(z6);
                                    }
                                    momentDraft.setCalendarRecheck(boolValueOf);
                                    momentDraft.setPublishCalendarTime(cursorQuery.getLong(columnIndexOrThrow36));
                                    if (cursorQuery.isNull(columnIndexOrThrow37)) {
                                        string17 = null;
                                    } else {
                                        string17 = cursorQuery.getString(columnIndexOrThrow37);
                                    }
                                    momentDraft.setNotesMomentAudioWave(string17);
                                    momentDraft.setVideoDuration(cursorQuery.getInt(columnIndexOrThrow38));
                                    arrayList.add(momentDraft);
                                }
                                cursorQuery.close();
                                roomSQLiteQueryAcquire.release();
                                return arrayList;
                            } catch (Throwable th) {
                                th = th;
                                cursorQuery.close();
                                roomSQLiteQueryAcquire.release();
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0w8o] */
                    /* JADX WARN: Type inference failed for: r0v1, types: [X.0w8s] */
                    /* JADX WARN: Type inference failed for: r0v2, types: [X.0w8p] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<MomentDraft>(this) { // from class: X.0w8o
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `moment_draft` (`publish_id`,`create_time`,`update_time`,`type`,`file_path`,`file_path_secondary`,`video_type`,`video_type_secondary`,`cover_file_path`,`cover_file_path_secondary`,`camera_facing`,`canvas_width`,`canvas_height`,`is_published`,`content_source`,`permission_type`,`part_see_user_list`,`painted`,`text_added`,`extra_upload_text`,`activity_video_type`,`activity_extra_json`,`extra_upload_frames`,`retake_count`,`beautify_id`,`zoom`,`enable_flash`,`publish_extra_json`,`real_dual_camera`,`filter_list`,`filter_extra_json`,`is_new_moment_spring`,`notes_moment_text`,`is_moment_calendar_upload`,`is_calendar_recheck`,`publish_calendar_time`,`notes_audio_wave`,`video_duration`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, MomentDraft momentDraft) {
                                Integer numValueOf;
                                MomentDraft momentDraft2 = momentDraft;
                                if (momentDraft2.getPublishId() == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, momentDraft2.getPublishId());
                                }
                                supportSQLiteStatement.bindLong(2, momentDraft2.getCreateTime());
                                supportSQLiteStatement.bindLong(3, momentDraft2.getUpdateTime());
                                supportSQLiteStatement.bindLong(4, momentDraft2.getType());
                                if (momentDraft2.getFilePath() == null) {
                                    supportSQLiteStatement.bindNull(5);
                                } else {
                                    supportSQLiteStatement.bindString(5, momentDraft2.getFilePath());
                                }
                                if (momentDraft2.getFilePathSecondary() == null) {
                                    supportSQLiteStatement.bindNull(6);
                                } else {
                                    supportSQLiteStatement.bindString(6, momentDraft2.getFilePathSecondary());
                                }
                                supportSQLiteStatement.bindLong(7, momentDraft2.getVideoType());
                                supportSQLiteStatement.bindLong(8, momentDraft2.getVideoTypeSecondary());
                                if (momentDraft2.getCoverFilePath() == null) {
                                    supportSQLiteStatement.bindNull(9);
                                } else {
                                    supportSQLiteStatement.bindString(9, momentDraft2.getCoverFilePath());
                                }
                                if (momentDraft2.getCoverFilePathSecondary() == null) {
                                    supportSQLiteStatement.bindNull(10);
                                } else {
                                    supportSQLiteStatement.bindString(10, momentDraft2.getCoverFilePathSecondary());
                                }
                                supportSQLiteStatement.bindLong(11, momentDraft2.getCameraFacing());
                                if (momentDraft2.getCanvasWidth() == null) {
                                    supportSQLiteStatement.bindNull(12);
                                } else {
                                    supportSQLiteStatement.bindLong(12, momentDraft2.getCanvasWidth().intValue());
                                }
                                if (momentDraft2.getCanvasHeight() == null) {
                                    supportSQLiteStatement.bindNull(13);
                                } else {
                                    supportSQLiteStatement.bindLong(13, momentDraft2.getCanvasHeight().intValue());
                                }
                                supportSQLiteStatement.bindLong(14, momentDraft2.isPublished() ? 1L : 0L);
                                if (momentDraft2.getSourceType() == null) {
                                    supportSQLiteStatement.bindNull(15);
                                } else {
                                    supportSQLiteStatement.bindString(15, momentDraft2.getSourceType());
                                }
                                supportSQLiteStatement.bindLong(16, momentDraft2.getPermissionType());
                                if (momentDraft2.getPartSeeUserListJson() == null) {
                                    supportSQLiteStatement.bindNull(17);
                                } else {
                                    supportSQLiteStatement.bindString(17, momentDraft2.getPartSeeUserListJson());
                                }
                                supportSQLiteStatement.bindLong(18, momentDraft2.getPainted());
                                supportSQLiteStatement.bindLong(19, momentDraft2.getTextAdded());
                                if (momentDraft2.getExtraUploadText() == null) {
                                    supportSQLiteStatement.bindNull(20);
                                } else {
                                    supportSQLiteStatement.bindString(20, momentDraft2.getExtraUploadText());
                                }
                                if (momentDraft2.getActivityVideoType() == null) {
                                    supportSQLiteStatement.bindNull(21);
                                } else {
                                    supportSQLiteStatement.bindString(21, momentDraft2.getActivityVideoType());
                                }
                                if (momentDraft2.getActivityExtraJson() == null) {
                                    supportSQLiteStatement.bindNull(22);
                                } else {
                                    supportSQLiteStatement.bindString(22, momentDraft2.getActivityExtraJson());
                                }
                                if (momentDraft2.getExtraUploadFrames() == null) {
                                    supportSQLiteStatement.bindNull(23);
                                } else {
                                    supportSQLiteStatement.bindString(23, momentDraft2.getExtraUploadFrames());
                                }
                                supportSQLiteStatement.bindLong(24, momentDraft2.getRetakeCount());
                                if (momentDraft2.getBeautifyId() == null) {
                                    supportSQLiteStatement.bindNull(25);
                                } else {
                                    supportSQLiteStatement.bindString(25, momentDraft2.getBeautifyId());
                                }
                                supportSQLiteStatement.bindDouble(26, momentDraft2.getZoom());
                                supportSQLiteStatement.bindLong(27, momentDraft2.getEnableFlash() ? 1L : 0L);
                                if (momentDraft2.getPublishExtraJson() == null) {
                                    supportSQLiteStatement.bindNull(28);
                                } else {
                                    supportSQLiteStatement.bindString(28, momentDraft2.getPublishExtraJson());
                                }
                                supportSQLiteStatement.bindLong(29, momentDraft2.isRealDualCamera() ? 1L : 0L);
                                if (momentDraft2.getFilterList() == null) {
                                    supportSQLiteStatement.bindNull(30);
                                } else {
                                    supportSQLiteStatement.bindString(30, momentDraft2.getFilterList());
                                }
                                if (momentDraft2.getFilterExtraJson() == null) {
                                    supportSQLiteStatement.bindNull(31);
                                } else {
                                    supportSQLiteStatement.bindString(31, momentDraft2.getFilterExtraJson());
                                }
                                supportSQLiteStatement.bindLong(32, momentDraft2.isNewMomentSpring() ? 1L : 0L);
                                if (momentDraft2.getNotesMomentText() == null) {
                                    supportSQLiteStatement.bindNull(33);
                                } else {
                                    supportSQLiteStatement.bindString(33, momentDraft2.getNotesMomentText());
                                }
                                supportSQLiteStatement.bindLong(34, momentDraft2.isMomentCalendarUpload() ? 1L : 0L);
                                if (momentDraft2.isCalendarRecheck() == null) {
                                    numValueOf = null;
                                } else {
                                    numValueOf = Integer.valueOf(momentDraft2.isCalendarRecheck().booleanValue() ? 1 : 0);
                                }
                                if (numValueOf == null) {
                                    supportSQLiteStatement.bindNull(35);
                                } else {
                                    supportSQLiteStatement.bindLong(35, numValueOf.intValue());
                                }
                                supportSQLiteStatement.bindLong(36, momentDraft2.getPublishCalendarTime());
                                if (momentDraft2.getNotesMomentAudioWave() == null) {
                                    supportSQLiteStatement.bindNull(37);
                                } else {
                                    supportSQLiteStatement.bindString(37, momentDraft2.getNotesMomentAudioWave());
                                }
                                supportSQLiteStatement.bindLong(38, momentDraft2.getVideoDuration());
                            }
                        };
                        this.LIZJ = new EntityDeletionOrUpdateAdapter<MomentDraft>(this) { // from class: X.0w8s
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM `moment_draft` WHERE `publish_id` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, MomentDraft momentDraft) {
                                MomentDraft momentDraft2 = momentDraft;
                                if (momentDraft2.getPublishId() == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, momentDraft2.getPublishId());
                                }
                            }
                        };
                        this.LIZLLL = new EntityDeletionOrUpdateAdapter<MomentDraft>(this) { // from class: X.0w8p
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "UPDATE OR REPLACE `moment_draft` SET `publish_id` = ?,`create_time` = ?,`update_time` = ?,`type` = ?,`file_path` = ?,`file_path_secondary` = ?,`video_type` = ?,`video_type_secondary` = ?,`cover_file_path` = ?,`cover_file_path_secondary` = ?,`camera_facing` = ?,`canvas_width` = ?,`canvas_height` = ?,`is_published` = ?,`content_source` = ?,`permission_type` = ?,`part_see_user_list` = ?,`painted` = ?,`text_added` = ?,`extra_upload_text` = ?,`activity_video_type` = ?,`activity_extra_json` = ?,`extra_upload_frames` = ?,`retake_count` = ?,`beautify_id` = ?,`zoom` = ?,`enable_flash` = ?,`publish_extra_json` = ?,`real_dual_camera` = ?,`filter_list` = ?,`filter_extra_json` = ?,`is_new_moment_spring` = ?,`notes_moment_text` = ?,`is_moment_calendar_upload` = ?,`is_calendar_recheck` = ?,`publish_calendar_time` = ?,`notes_audio_wave` = ?,`video_duration` = ? WHERE `publish_id` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, MomentDraft momentDraft) {
                                Integer numValueOf;
                                MomentDraft momentDraft2 = momentDraft;
                                if (momentDraft2.getPublishId() == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, momentDraft2.getPublishId());
                                }
                                supportSQLiteStatement.bindLong(2, momentDraft2.getCreateTime());
                                supportSQLiteStatement.bindLong(3, momentDraft2.getUpdateTime());
                                supportSQLiteStatement.bindLong(4, momentDraft2.getType());
                                if (momentDraft2.getFilePath() == null) {
                                    supportSQLiteStatement.bindNull(5);
                                } else {
                                    supportSQLiteStatement.bindString(5, momentDraft2.getFilePath());
                                }
                                if (momentDraft2.getFilePathSecondary() == null) {
                                    supportSQLiteStatement.bindNull(6);
                                } else {
                                    supportSQLiteStatement.bindString(6, momentDraft2.getFilePathSecondary());
                                }
                                supportSQLiteStatement.bindLong(7, momentDraft2.getVideoType());
                                supportSQLiteStatement.bindLong(8, momentDraft2.getVideoTypeSecondary());
                                if (momentDraft2.getCoverFilePath() == null) {
                                    supportSQLiteStatement.bindNull(9);
                                } else {
                                    supportSQLiteStatement.bindString(9, momentDraft2.getCoverFilePath());
                                }
                                if (momentDraft2.getCoverFilePathSecondary() == null) {
                                    supportSQLiteStatement.bindNull(10);
                                } else {
                                    supportSQLiteStatement.bindString(10, momentDraft2.getCoverFilePathSecondary());
                                }
                                supportSQLiteStatement.bindLong(11, momentDraft2.getCameraFacing());
                                if (momentDraft2.getCanvasWidth() == null) {
                                    supportSQLiteStatement.bindNull(12);
                                } else {
                                    supportSQLiteStatement.bindLong(12, momentDraft2.getCanvasWidth().intValue());
                                }
                                if (momentDraft2.getCanvasHeight() == null) {
                                    supportSQLiteStatement.bindNull(13);
                                } else {
                                    supportSQLiteStatement.bindLong(13, momentDraft2.getCanvasHeight().intValue());
                                }
                                supportSQLiteStatement.bindLong(14, momentDraft2.isPublished() ? 1L : 0L);
                                if (momentDraft2.getSourceType() == null) {
                                    supportSQLiteStatement.bindNull(15);
                                } else {
                                    supportSQLiteStatement.bindString(15, momentDraft2.getSourceType());
                                }
                                supportSQLiteStatement.bindLong(16, momentDraft2.getPermissionType());
                                if (momentDraft2.getPartSeeUserListJson() == null) {
                                    supportSQLiteStatement.bindNull(17);
                                } else {
                                    supportSQLiteStatement.bindString(17, momentDraft2.getPartSeeUserListJson());
                                }
                                supportSQLiteStatement.bindLong(18, momentDraft2.getPainted());
                                supportSQLiteStatement.bindLong(19, momentDraft2.getTextAdded());
                                if (momentDraft2.getExtraUploadText() == null) {
                                    supportSQLiteStatement.bindNull(20);
                                } else {
                                    supportSQLiteStatement.bindString(20, momentDraft2.getExtraUploadText());
                                }
                                if (momentDraft2.getActivityVideoType() == null) {
                                    supportSQLiteStatement.bindNull(21);
                                } else {
                                    supportSQLiteStatement.bindString(21, momentDraft2.getActivityVideoType());
                                }
                                if (momentDraft2.getActivityExtraJson() == null) {
                                    supportSQLiteStatement.bindNull(22);
                                } else {
                                    supportSQLiteStatement.bindString(22, momentDraft2.getActivityExtraJson());
                                }
                                if (momentDraft2.getExtraUploadFrames() == null) {
                                    supportSQLiteStatement.bindNull(23);
                                } else {
                                    supportSQLiteStatement.bindString(23, momentDraft2.getExtraUploadFrames());
                                }
                                supportSQLiteStatement.bindLong(24, momentDraft2.getRetakeCount());
                                if (momentDraft2.getBeautifyId() == null) {
                                    supportSQLiteStatement.bindNull(25);
                                } else {
                                    supportSQLiteStatement.bindString(25, momentDraft2.getBeautifyId());
                                }
                                supportSQLiteStatement.bindDouble(26, momentDraft2.getZoom());
                                supportSQLiteStatement.bindLong(27, momentDraft2.getEnableFlash() ? 1L : 0L);
                                if (momentDraft2.getPublishExtraJson() == null) {
                                    supportSQLiteStatement.bindNull(28);
                                } else {
                                    supportSQLiteStatement.bindString(28, momentDraft2.getPublishExtraJson());
                                }
                                supportSQLiteStatement.bindLong(29, momentDraft2.isRealDualCamera() ? 1L : 0L);
                                if (momentDraft2.getFilterList() == null) {
                                    supportSQLiteStatement.bindNull(30);
                                } else {
                                    supportSQLiteStatement.bindString(30, momentDraft2.getFilterList());
                                }
                                if (momentDraft2.getFilterExtraJson() == null) {
                                    supportSQLiteStatement.bindNull(31);
                                } else {
                                    supportSQLiteStatement.bindString(31, momentDraft2.getFilterExtraJson());
                                }
                                supportSQLiteStatement.bindLong(32, momentDraft2.isNewMomentSpring() ? 1L : 0L);
                                if (momentDraft2.getNotesMomentText() == null) {
                                    supportSQLiteStatement.bindNull(33);
                                } else {
                                    supportSQLiteStatement.bindString(33, momentDraft2.getNotesMomentText());
                                }
                                supportSQLiteStatement.bindLong(34, momentDraft2.isMomentCalendarUpload() ? 1L : 0L);
                                if (momentDraft2.isCalendarRecheck() == null) {
                                    numValueOf = null;
                                } else {
                                    numValueOf = Integer.valueOf(momentDraft2.isCalendarRecheck().booleanValue() ? 1 : 0);
                                }
                                if (numValueOf == null) {
                                    supportSQLiteStatement.bindNull(35);
                                } else {
                                    supportSQLiteStatement.bindLong(35, numValueOf.intValue());
                                }
                                supportSQLiteStatement.bindLong(36, momentDraft2.getPublishCalendarTime());
                                if (momentDraft2.getNotesMomentAudioWave() == null) {
                                    supportSQLiteStatement.bindNull(37);
                                } else {
                                    supportSQLiteStatement.bindString(37, momentDraft2.getNotesMomentAudioWave());
                                }
                                supportSQLiteStatement.bindLong(38, momentDraft2.getVideoDuration());
                                if (momentDraft2.getPublishId() == null) {
                                    supportSQLiteStatement.bindNull(39);
                                } else {
                                    supportSQLiteStatement.bindString(39, momentDraft2.getPublishId());
                                }
                            }
                        };
                        new SharedSQLiteStatement(this) { // from class: X.0w8v
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM moment_draft";
                            }
                        };
                    }

                    @Override // X.InterfaceC1773250w8W
                    public final void LIZ(List<MomentDraft> list) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            insert((Iterable) list);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC1773250w8W
                    public final void LIZIZ(MomentDraft momentDraft) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            handle(momentDraft);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC1773250w8W
                    public final void delete(List<MomentDraft> list) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            handleMultiple(list);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }
                };
            }
            c1773460w8r = this.LIZ;
        }
        return c1773460w8r;
    }

    @Override // androidx.room.RoomDatabase
    public final InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "moment_draft");
    }

    @Override // androidx.room.RoomDatabase
    public final void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `moment_draft`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            writableDatabase.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.inTransaction()) {
                writableDatabase.execSQL("VACUUM");
            }
        }
    }

    @Override // androidx.room.RoomDatabase
    public final List<Migration> getAutoMigrations(Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> map) {
        return Arrays.asList(new Migration[0]);
    }

    @Override // androidx.room.RoomDatabase
    public final SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration databaseConfiguration) {
        RoomOpenHelper roomOpenHelper = new RoomOpenHelper(databaseConfiguration, new RoomOpenHelper.Delegate() { // from class: X.0w93
            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void onPostMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void onPreMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
                DBUtil.dropFtsSyncTriggers(supportSQLiteDatabase);
            }

            {
                super(17);
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void createAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `moment_draft` (`publish_id` TEXT NOT NULL, `create_time` INTEGER NOT NULL, `update_time` INTEGER NOT NULL, `type` INTEGER NOT NULL, `file_path` TEXT, `file_path_secondary` TEXT, `video_type` INTEGER NOT NULL, `video_type_secondary` INTEGER NOT NULL, `cover_file_path` TEXT, `cover_file_path_secondary` TEXT, `camera_facing` INTEGER NOT NULL, `canvas_width` INTEGER, `canvas_height` INTEGER, `is_published` INTEGER NOT NULL, `content_source` TEXT NOT NULL, `permission_type` INTEGER NOT NULL, `part_see_user_list` TEXT NOT NULL, `painted` INTEGER NOT NULL, `text_added` INTEGER NOT NULL, `extra_upload_text` TEXT NOT NULL, `activity_video_type` TEXT, `activity_extra_json` TEXT, `extra_upload_frames` TEXT NOT NULL, `retake_count` INTEGER NOT NULL, `beautify_id` TEXT NOT NULL, `zoom` REAL NOT NULL, `enable_flash` INTEGER NOT NULL, `publish_extra_json` TEXT NOT NULL, `real_dual_camera` INTEGER NOT NULL, `filter_list` TEXT NOT NULL, `filter_extra_json` TEXT NOT NULL, `is_new_moment_spring` INTEGER NOT NULL, `notes_moment_text` TEXT NOT NULL, `is_moment_calendar_upload` INTEGER NOT NULL, `is_calendar_recheck` INTEGER, `publish_calendar_time` INTEGER NOT NULL, `notes_audio_wave` TEXT NOT NULL, `video_duration` INTEGER NOT NULL, PRIMARY KEY(`publish_id`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                supportSQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '605d29490d83ce8801854b8744dd4684')");
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void onCreate(SupportSQLiteDatabase supportSQLiteDatabase) {
                List<RoomDatabase.Callback> list = this.LIZ.mCallbacks;
                if (list != null) {
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        this.LIZ.mCallbacks.get(i).onCreate(supportSQLiteDatabase);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void dropAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `moment_draft`");
                List<RoomDatabase.Callback> list = this.LIZ.mCallbacks;
                if (list != null) {
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        this.LIZ.mCallbacks.get(i).onDestructiveMigration(supportSQLiteDatabase);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void onOpen(SupportSQLiteDatabase supportSQLiteDatabase) {
                this.LIZ.mDatabase = supportSQLiteDatabase;
                this.LIZ.internalInitInvalidationTracker(supportSQLiteDatabase);
                List<RoomDatabase.Callback> list = this.LIZ.mCallbacks;
                if (list != null) {
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        this.LIZ.mCallbacks.get(i).onOpen(supportSQLiteDatabase);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final RoomOpenHelper.ValidationResult onValidateSchema(SupportSQLiteDatabase supportSQLiteDatabase) {
                HashMap map = new HashMap(38);
                map.put("publish_id", new TableInfo.Column("publish_id", "TEXT", true, 1, null, 1));
                map.put("create_time", new TableInfo.Column("create_time", "INTEGER", true, 0, null, 1));
                map.put("update_time", new TableInfo.Column("update_time", "INTEGER", true, 0, null, 1));
                map.put("type", new TableInfo.Column("type", "INTEGER", true, 0, null, 1));
                map.put("file_path", new TableInfo.Column("file_path", "TEXT", false, 0, null, 1));
                map.put("file_path_secondary", new TableInfo.Column("file_path_secondary", "TEXT", false, 0, null, 1));
                map.put("video_type", new TableInfo.Column("video_type", "INTEGER", true, 0, null, 1));
                map.put("video_type_secondary", new TableInfo.Column("video_type_secondary", "INTEGER", true, 0, null, 1));
                map.put("cover_file_path", new TableInfo.Column("cover_file_path", "TEXT", false, 0, null, 1));
                map.put("cover_file_path_secondary", new TableInfo.Column("cover_file_path_secondary", "TEXT", false, 0, null, 1));
                map.put("camera_facing", new TableInfo.Column("camera_facing", "INTEGER", true, 0, null, 1));
                map.put("canvas_width", new TableInfo.Column("canvas_width", "INTEGER", false, 0, null, 1));
                map.put("canvas_height", new TableInfo.Column("canvas_height", "INTEGER", false, 0, null, 1));
                map.put("is_published", new TableInfo.Column("is_published", "INTEGER", true, 0, null, 1));
                map.put("content_source", new TableInfo.Column("content_source", "TEXT", true, 0, null, 1));
                map.put("permission_type", new TableInfo.Column("permission_type", "INTEGER", true, 0, null, 1));
                map.put("part_see_user_list", new TableInfo.Column("part_see_user_list", "TEXT", true, 0, null, 1));
                map.put("painted", new TableInfo.Column("painted", "INTEGER", true, 0, null, 1));
                map.put("text_added", new TableInfo.Column("text_added", "INTEGER", true, 0, null, 1));
                map.put("extra_upload_text", new TableInfo.Column("extra_upload_text", "TEXT", true, 0, null, 1));
                map.put("activity_video_type", new TableInfo.Column("activity_video_type", "TEXT", false, 0, null, 1));
                map.put("activity_extra_json", new TableInfo.Column("activity_extra_json", "TEXT", false, 0, null, 1));
                map.put("extra_upload_frames", new TableInfo.Column("extra_upload_frames", "TEXT", true, 0, null, 1));
                map.put("retake_count", new TableInfo.Column("retake_count", "INTEGER", true, 0, null, 1));
                map.put("beautify_id", new TableInfo.Column("beautify_id", "TEXT", true, 0, null, 1));
                map.put("zoom", new TableInfo.Column("zoom", "REAL", true, 0, null, 1));
                map.put("enable_flash", new TableInfo.Column("enable_flash", "INTEGER", true, 0, null, 1));
                map.put("publish_extra_json", new TableInfo.Column("publish_extra_json", "TEXT", true, 0, null, 1));
                map.put("real_dual_camera", new TableInfo.Column("real_dual_camera", "INTEGER", true, 0, null, 1));
                map.put("filter_list", new TableInfo.Column("filter_list", "TEXT", true, 0, null, 1));
                map.put("filter_extra_json", new TableInfo.Column("filter_extra_json", "TEXT", true, 0, null, 1));
                map.put("is_new_moment_spring", new TableInfo.Column("is_new_moment_spring", "INTEGER", true, 0, null, 1));
                map.put("notes_moment_text", new TableInfo.Column("notes_moment_text", "TEXT", true, 0, null, 1));
                map.put("is_moment_calendar_upload", new TableInfo.Column("is_moment_calendar_upload", "INTEGER", true, 0, null, 1));
                map.put("is_calendar_recheck", new TableInfo.Column("is_calendar_recheck", "INTEGER", false, 0, null, 1));
                map.put("publish_calendar_time", new TableInfo.Column("publish_calendar_time", "INTEGER", true, 0, null, 1));
                map.put("notes_audio_wave", new TableInfo.Column("notes_audio_wave", "TEXT", true, 0, null, 1));
                map.put("video_duration", new TableInfo.Column("video_duration", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo = new TableInfo("moment_draft", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(supportSQLiteDatabase, "moment_draft");
                if (!tableInfo.equals(tableInfo2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("moment_draft(com.ss.android.ugc.aweme.closefriends.runtime.data.draft.MomentDraft).\n Expected:\n");
                    sb.append(tableInfo);
                    sb.append("\n Found:\n");
                    sb.append(tableInfo2);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb));
                }
                return new RoomOpenHelper.ValidationResult(true, null);
            }
        }, "605d29490d83ce8801854b8744dd4684", "fd833e90997c701d28295ef4fadc834f");
        SupportSQLiteOpenHelper.Configuration.Builder builder = SupportSQLiteOpenHelper.Configuration.builder(databaseConfiguration.context);
        builder.name(databaseConfiguration.name);
        builder.callback(roomOpenHelper);
        return databaseConfiguration.sqliteOpenHelperFactory.create(builder.build());
    }
}
