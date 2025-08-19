package com.bytedance.ies.ugc.aweme.classroom.bean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class Cell implements Serializable {

    @SerializedName("aweme_banner")
    public final Banner banner;

    @SerializedName("aweme_block")
    public final Block block;

    @SerializedName("cell_id")
    public final Long cellId;

    @SerializedName("cell_id_str")
    public final String cellIdStr;

    @SerializedName("aweme_course")
    public final Course courseInfo;

    @SerializedName("aweme_goods")
    public final Goods goods;

    @SerializedName("aweme_item")
    public final Item item;

    @SerializedName("aweme_lesson")
    public final Lesson lesson;

    @SerializedName("aweme_lesson_unit")
    public final LessonUnit lessonUnit;

    @SerializedName("cell_type")
    public final Long type;

    @SerializedName("aweme_user")
    public final UserInfo userInfo;

    public final Cell copy(Long l, Long l2, String str, Goods goods, Item item, UserInfo userInfo, Block block, Banner banner, Course course, Lesson lesson, LessonUnit lessonUnit) {
        return new Cell(l, l2, str, goods, item, userInfo, block, banner, course, lesson, lessonUnit);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Cell)) {
            return false;
        }
        Cell cell = (Cell) obj;
        return Intrinsics.areEqual(this.type, cell.type) && Intrinsics.areEqual(this.cellId, cell.cellId) && Intrinsics.areEqual(this.cellIdStr, cell.cellIdStr) && Intrinsics.areEqual(this.goods, cell.goods) && Intrinsics.areEqual(this.item, cell.item) && Intrinsics.areEqual(this.userInfo, cell.userInfo) && Intrinsics.areEqual(this.block, cell.block) && Intrinsics.areEqual(this.banner, cell.banner) && Intrinsics.areEqual(this.courseInfo, cell.courseInfo) && Intrinsics.areEqual(this.lesson, cell.lesson) && Intrinsics.areEqual(this.lessonUnit, cell.lessonUnit);
    }

    public int hashCode() {
        Long l = this.type;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.cellId;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.cellIdStr;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Goods goods = this.goods;
        int iHashCode4 = (iHashCode3 + (goods == null ? 0 : goods.hashCode())) * 31;
        Item item = this.item;
        int iHashCode5 = (iHashCode4 + (item == null ? 0 : item.hashCode())) * 31;
        UserInfo userInfo = this.userInfo;
        int iHashCode6 = (iHashCode5 + (userInfo == null ? 0 : userInfo.hashCode())) * 31;
        Block block = this.block;
        int iHashCode7 = (iHashCode6 + (block == null ? 0 : block.hashCode())) * 31;
        Banner banner = this.banner;
        int iHashCode8 = (iHashCode7 + (banner == null ? 0 : banner.hashCode())) * 31;
        Course course = this.courseInfo;
        int iHashCode9 = (iHashCode8 + (course == null ? 0 : course.hashCode())) * 31;
        Lesson lesson = this.lesson;
        int iHashCode10 = (iHashCode9 + (lesson == null ? 0 : lesson.hashCode())) * 31;
        LessonUnit lessonUnit = this.lessonUnit;
        return iHashCode10 + (lessonUnit != null ? lessonUnit.hashCode() : 0);
    }

    public String toString() {
        return "Cell(type=" + this.type + ", cellId=" + this.cellId + ", cellIdStr=" + this.cellIdStr + ", goods=" + this.goods + ", item=" + this.item + ", userInfo=" + this.userInfo + ", block=" + this.block + ", banner=" + this.banner + ", courseInfo=" + this.courseInfo + ", lesson=" + this.lesson + ", lessonUnit=" + this.lessonUnit + ')';
    }

    public final Banner getBanner() {
        return this.banner;
    }

    public final Block getBlock() {
        return this.block;
    }

    public final Long getCellId() {
        return this.cellId;
    }

    public final String getCellIdStr() {
        return this.cellIdStr;
    }

    public final Course getCourseInfo() {
        return this.courseInfo;
    }

    public final Goods getGoods() {
        return this.goods;
    }

    public final Item getItem() {
        return this.item;
    }

    public final Lesson getLesson() {
        return this.lesson;
    }

    public final LessonUnit getLessonUnit() {
        return this.lessonUnit;
    }

    public final Long getType() {
        return this.type;
    }

    public final UserInfo getUserInfo() {
        return this.userInfo;
    }

    public Cell() {
        this(null, null, "", null, null, null, null, null, null, null, null);
    }

    public Cell(Long l, Long l2, String str, Goods goods, Item item, UserInfo userInfo, Block block, Banner banner, Course course, Lesson lesson, LessonUnit lessonUnit) {
        this.type = l;
        this.cellId = l2;
        this.cellIdStr = str;
        this.goods = goods;
        this.item = item;
        this.userInfo = userInfo;
        this.block = block;
        this.banner = banner;
        this.courseInfo = course;
        this.lesson = lesson;
        this.lessonUnit = lessonUnit;
    }
}
